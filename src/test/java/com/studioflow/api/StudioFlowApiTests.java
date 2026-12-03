package com.studioflow.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment=SpringBootTest.WebEnvironment.RANDOM_PORT) @AutoConfigureMockMvc
class StudioFlowApiTests {
 @Autowired MockMvc mvc;
 private String client(String email,String name){return "{\"fullName\":\""+name+"\",\"email\":\""+email+"\",\"phoneNumber\":\"555-0100\",\"address\":\"Studio address\"}";}
 private String project(String name,long clientId,String status,String budget,String start,String end){return "{\"projectName\":\""+name+"\",\"description\":\"Interior design\",\"clientId\":"+clientId+",\"projectType\":\"RESIDENTIAL\",\"projectStatus\":\""+status+"\",\"estimatedBudget\":"+budget+",\"startDate\":\""+start+"\",\"expectedEndDate\":\""+end+"\"}";}
 @Test void clientCrudAndDuplicateEmail() throws Exception {
  String created=mvc.perform(post("/api/clients").contentType(MediaType.APPLICATION_JSON).content(client("one@example.com","Rajesh"))).andExpect(status().isCreated()).andExpect(jsonPath("$.id").exists()).andReturn().getResponse().getContentAsString();
  long id=((Number)com.jayway.jsonpath.JsonPath.read(created,"$.id")).longValue();
  mvc.perform(get("/api/clients/search").param("name","raj")).andExpect(status().isOk()).andExpect(jsonPath("$[0].fullName").value("Rajesh"));
  mvc.perform(put("/api/clients/"+id).contentType(MediaType.APPLICATION_JSON).content(client("one@example.com","Rajesh Updated"))).andExpect(status().isOk()).andExpect(jsonPath("$.fullName").value("Rajesh Updated"));
  mvc.perform(post("/api/clients").contentType(MediaType.APPLICATION_JSON).content(client("ONE@example.com","Duplicate"))).andExpect(status().isConflict());
  mvc.perform(delete("/api/clients/"+id)).andExpect(status().isNoContent());
  mvc.perform(get("/api/clients/"+id)).andExpect(status().isNotFound());
 }
 @Test void projectCrudFiltersPaginationAndClientDeleteConflict() throws Exception {
  String response=mvc.perform(post("/api/clients").contentType(MediaType.APPLICATION_JSON).content(client("project@example.com","Client A"))).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
  long id=((Number)com.jayway.jsonpath.JsonPath.read(response,"$.id")).longValue();
  String projectCreated=mvc.perform(post("/api/projects").contentType(MediaType.APPLICATION_JSON).content(project("Apartment Refresh",id,"DESIGN","12000.00","2026-01-01","2026-04-01"))).andExpect(status().isCreated()).andExpect(jsonPath("$.clientId").value(id)).andReturn().getResponse().getContentAsString();
  long projectId=((Number)com.jayway.jsonpath.JsonPath.read(projectCreated,"$.id")).longValue();
  mvc.perform(post("/api/projects").contentType(MediaType.APPLICATION_JSON).content("{\"projectName\":\"Office Suite\",\"clientId\":"+id+",\"projectType\":\"OFFICE\"}")).andExpect(status().isCreated());
  mvc.perform(get("/api/projects/search").param("name","apartment")).andExpect(status().isOk()).andExpect(jsonPath("$.content[0].projectName").value("Apartment Refresh"));
  mvc.perform(get("/api/projects/type/OFFICE")).andExpect(status().isOk()).andExpect(jsonPath("$.content[0].projectName").value("Office Suite"));
  mvc.perform(get("/api/projects").param("page","0").param("size","1").param("sortBy","projectName").param("direction","asc")).andExpect(status().isOk()).andExpect(jsonPath("$.content[0].projectName").value("Apartment Refresh")).andExpect(jsonPath("$.page.totalElements").value(2));
  mvc.perform(get("/api/projects").param("page","1").param("size","1").param("sortBy","projectName").param("direction","asc")).andExpect(status().isOk()).andExpect(jsonPath("$.content[0].projectName").value("Office Suite"));
  mvc.perform(get("/api/projects/status/DESIGN").param("page","0").param("size","1")).andExpect(status().isOk()).andExpect(jsonPath("$.page.totalElements").value(1));
  mvc.perform(get("/api/projects/status/UNKNOWN")).andExpect(status().isBadRequest());
  mvc.perform(get("/api/projects").param("page","-1")).andExpect(status().isBadRequest());
  mvc.perform(delete("/api/clients/"+id)).andExpect(status().isConflict());
  mvc.perform(get("/api/projects/client/"+id)).andExpect(status().isOk()).andExpect(jsonPath("$[0].projectName").value("Apartment Refresh"));
  mvc.perform(put("/api/projects/"+projectId).contentType(MediaType.APPLICATION_JSON).content(project("Apartment Update",id,"ON_HOLD","12000.00","2026-01-01","2026-04-01"))).andExpect(status().isOk()).andExpect(jsonPath("$.projectStatus").value("ON_HOLD"));
  mvc.perform(delete("/api/projects/"+projectId)).andExpect(status().isNoContent());
  mvc.perform(get("/api/projects/"+projectId)).andExpect(status().isNotFound());
 }
 @Test void rejectsInvalidRequestsAndInvalidProjectDates() throws Exception {
  mvc.perform(post("/api/clients").contentType(MediaType.APPLICATION_JSON).content("{\"fullName\":\"\",\"email\":\"bad\",\"phoneNumber\":\"\"}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.fields.email").exists());
  String response=mvc.perform(post("/api/clients").contentType(MediaType.APPLICATION_JSON).content(client("dates@example.com","Date Client"))).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
  long id=((Number)com.jayway.jsonpath.JsonPath.read(response,"$.id")).longValue();
  mvc.perform(post("/api/projects").contentType(MediaType.APPLICATION_JSON).content(project("Bad dates",id,"PLANNING","5","2026-05-01","2026-04-01"))).andExpect(status().isBadRequest());
  mvc.perform(post("/api/projects").contentType(MediaType.APPLICATION_JSON).content(project("Bad budget",id,"PLANNING","-5","2026-04-01","2026-05-01"))).andExpect(status().isBadRequest());
  mvc.perform(post("/api/projects").contentType(MediaType.APPLICATION_JSON).content(project("Missing client",123456,"PLANNING","5","2026-04-01","2026-05-01"))).andExpect(status().isNotFound());
 }
 @Test void projectTasksProgressPaymentsExpensesAndFeedback() throws Exception {
  String c=mvc.perform(post("/api/clients").contentType(MediaType.APPLICATION_JSON).content(client("business@example.com","Business Client"))).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
  long clientId=((Number)com.jayway.jsonpath.JsonPath.read(c,"$.id")).longValue();
  String p=mvc.perform(post("/api/projects").contentType(MediaType.APPLICATION_JSON).content(project("Business project",clientId,"IN_PROGRESS","100.00","2026-01-01","2026-06-01"))).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
  long projectId=((Number)com.jayway.jsonpath.JsonPath.read(p,"$.id")).longValue();
  mvc.perform(post("/api/projects/"+projectId+"/tasks").contentType(MediaType.APPLICATION_JSON).content("{\"title\":\"Choose materials\",\"status\":\"COMPLETED\"}")).andExpect(status().isCreated());
  mvc.perform(post("/api/projects/"+projectId+"/tasks").contentType(MediaType.APPLICATION_JSON).content("{\"title\":\"Install lighting\"}")).andExpect(status().isCreated());
  mvc.perform(get("/api/projects/"+projectId+"/progress")).andExpect(status().isOk()).andExpect(jsonPath("$.totalTasks").value(2)).andExpect(jsonPath("$.completedTasks").value(1)).andExpect(jsonPath("$.completionPercentage").value(50));
  mvc.perform(post("/api/projects/"+projectId+"/payments").contentType(MediaType.APPLICATION_JSON).content("{\"amount\":60,\"note\":\"Deposit\"}")).andExpect(status().isCreated());
  mvc.perform(post("/api/projects/"+projectId+"/payments").contentType(MediaType.APPLICATION_JSON).content("{\"amount\":50}")).andExpect(status().isBadRequest());
  mvc.perform(post("/api/projects/"+projectId+"/expenses").contentType(MediaType.APPLICATION_JSON).content("{\"amount\":30,\"category\":\"Materials\"}")).andExpect(status().isCreated());
  mvc.perform(post("/api/projects/"+projectId+"/expenses").contentType(MediaType.APPLICATION_JSON).content("{\"amount\":80,\"category\":\"Furniture\"}")).andExpect(status().isBadRequest());
  mvc.perform(get("/api/projects/"+projectId+"/financials")).andExpect(status().isOk()).andExpect(jsonPath("$.totalPayments").value(60)).andExpect(jsonPath("$.outstandingPayment").value(40)).andExpect(jsonPath("$.totalExpenses").value(30)).andExpect(jsonPath("$.budgetRemaining").value(70));
  mvc.perform(post("/api/projects/"+projectId+"/feedback").contentType(MediaType.APPLICATION_JSON).content("{\"rating\":5,\"comment\":\"Excellent work\"}")).andExpect(status().isCreated()).andExpect(jsonPath("$.rating").value(5));
  mvc.perform(post("/api/projects/"+projectId+"/feedback").contentType(MediaType.APPLICATION_JSON).content("{\"rating\":6}")).andExpect(status().isBadRequest());
 }
}
