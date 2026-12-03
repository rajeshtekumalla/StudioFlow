package com.studioflow.api.repository;
import com.studioflow.api.entity.*; import org.springframework.data.domain.*; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import jakarta.persistence.LockModeType; import java.util.List; import java.util.Optional;
public interface ProjectRepository extends JpaRepository<Project,Long> {
 @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select p from Project p where p.id=:id") Optional<Project> findByIdForUpdate(@Param("id") Long id);
 List<Project> findByClientIdOrderByCreatedAtDesc(Long clientId);
 Page<Project> findByProjectStatus(ProjectStatus status,Pageable pageable);
 Page<Project> findByProjectType(ProjectType type,Pageable pageable);
 Page<Project> findByClientId(Long clientId,Pageable pageable);
 Page<Project> findByProjectNameContainingIgnoreCase(String name,Pageable pageable);
 boolean existsByClientId(Long clientId);
}
