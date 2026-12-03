package com.studioflow.api.repository;
import com.studioflow.api.entity.ClientFeedback; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface ClientFeedbackRepository extends JpaRepository<ClientFeedback,Long> { List<ClientFeedback> findByProjectIdOrderByCreatedAtDesc(Long projectId); }
