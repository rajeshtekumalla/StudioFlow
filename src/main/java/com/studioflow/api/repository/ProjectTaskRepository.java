package com.studioflow.api.repository;
import com.studioflow.api.entity.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface ProjectTaskRepository extends JpaRepository<ProjectTask,Long> { List<ProjectTask> findByProjectIdOrderByDueDateAsc(Long projectId); long countByProjectId(Long projectId); long countByProjectIdAndStatus(Long projectId,TaskStatus status); }
