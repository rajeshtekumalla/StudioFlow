package com.studioflow.api.service;
import com.studioflow.api.dto.*; import com.studioflow.api.entity.*; import com.studioflow.api.exception.ResourceNotFoundException; import com.studioflow.api.repository.ProjectTaskRepository; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service @Transactional public class TaskService {
 private final ProjectTaskRepository tasks; private final ProjectService projects;
 public TaskService(ProjectTaskRepository tasks,ProjectService projects){this.tasks=tasks;this.projects=projects;}
 public TaskResponseDTO create(Long projectId,TaskRequestDTO d){ProjectTask t=new ProjectTask();t.setProject(projects.requireEntity(projectId));apply(t,d);return response(tasks.save(t));}
 public TaskResponseDTO update(Long projectId,Long taskId,TaskRequestDTO d){ProjectTask t=require(projectId,taskId);apply(t,d);return response(tasks.save(t));}
 @Transactional(readOnly=true) public List<TaskResponseDTO> list(Long projectId){projects.requireEntity(projectId);return tasks.findByProjectIdOrderByDueDateAsc(projectId).stream().map(TaskService::response).toList();}
 @Transactional(readOnly=true) public ProjectProgressDTO progress(Long projectId){projects.requireEntity(projectId);long total=tasks.countByProjectId(projectId),done=tasks.countByProjectIdAndStatus(projectId,TaskStatus.COMPLETED);return new ProjectProgressDTO(projectId,total,done,total==0?0:(int)Math.round(done*100.0/total));}
 public void delete(Long projectId,Long taskId){tasks.delete(require(projectId,taskId));}
 private ProjectTask require(Long p,Long id){return tasks.findById(id).filter(t->t.getProject().getId().equals(p)).orElseThrow(()->new ResourceNotFoundException("Task with id '"+id+"' was not found in project '"+p+"'"));}
 private static void apply(ProjectTask t,TaskRequestDTO d){t.setTitle(d.title().trim());t.setDescription(d.description());if(d.status()!=null)t.setStatus(d.status());t.setDueDate(d.dueDate());}
 private static TaskResponseDTO response(ProjectTask t){return new TaskResponseDTO(t.getId(),t.getProject().getId(),t.getTitle(),t.getDescription(),t.getStatus(),t.getDueDate(),t.getCreatedAt(),t.getUpdatedAt());}
}
