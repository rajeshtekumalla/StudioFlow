package com.studioflow.api.controller;
import com.studioflow.api.dto.*; import com.studioflow.api.service.*; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/projects/{projectId}")
public class ProjectBusinessController {
 private final TaskService tasks; private final PaymentService payments; private final ExpenseService expenses; private final FeedbackService feedback;
 public ProjectBusinessController(TaskService tasks,PaymentService payments,ExpenseService expenses,FeedbackService feedback){this.tasks=tasks;this.payments=payments;this.expenses=expenses;this.feedback=feedback;}
 @PostMapping("/tasks") public ResponseEntity<TaskResponseDTO> createTask(@PathVariable Long projectId,@Valid @RequestBody TaskRequestDTO d){return ResponseEntity.status(HttpStatus.CREATED).body(tasks.create(projectId,d));}
 @GetMapping("/tasks") public List<TaskResponseDTO> tasks(@PathVariable Long projectId){return tasks.list(projectId);}
 @PutMapping("/tasks/{taskId}") public TaskResponseDTO updateTask(@PathVariable Long projectId,@PathVariable Long taskId,@Valid @RequestBody TaskRequestDTO d){return tasks.update(projectId,taskId,d);}
 @DeleteMapping("/tasks/{taskId}") public ResponseEntity<Void> deleteTask(@PathVariable Long projectId,@PathVariable Long taskId){tasks.delete(projectId,taskId);return ResponseEntity.noContent().build();}
 @GetMapping("/progress") public ProjectProgressDTO progress(@PathVariable Long projectId){return tasks.progress(projectId);}
 @PostMapping("/payments") public ResponseEntity<PaymentResponseDTO> addPayment(@PathVariable Long projectId,@Valid @RequestBody PaymentRequestDTO d){return ResponseEntity.status(HttpStatus.CREATED).body(payments.add(projectId,d));}
 @GetMapping("/payments") public List<PaymentResponseDTO> payments(@PathVariable Long projectId){return payments.list(projectId);}
 @GetMapping("/financials") public ProjectFinancialSummaryDTO financials(@PathVariable Long projectId){return payments.summary(projectId);}
 @PostMapping("/expenses") public ResponseEntity<ExpenseResponseDTO> addExpense(@PathVariable Long projectId,@Valid @RequestBody ExpenseRequestDTO d){return ResponseEntity.status(HttpStatus.CREATED).body(expenses.add(projectId,d));}
 @GetMapping("/expenses") public List<ExpenseResponseDTO> expenses(@PathVariable Long projectId){return expenses.list(projectId);}
 @PostMapping("/feedback") public ResponseEntity<FeedbackResponseDTO> addFeedback(@PathVariable Long projectId,@Valid @RequestBody FeedbackRequestDTO d){return ResponseEntity.status(HttpStatus.CREATED).body(feedback.add(projectId,d));}
 @GetMapping("/feedback") public List<FeedbackResponseDTO> feedback(@PathVariable Long projectId){return feedback.list(projectId);}
}
