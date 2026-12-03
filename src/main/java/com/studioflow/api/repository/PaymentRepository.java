package com.studioflow.api.repository;
import com.studioflow.api.entity.Payment; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import java.math.BigDecimal; import java.util.List;
public interface PaymentRepository extends JpaRepository<Payment,Long> { List<Payment> findByProjectIdOrderByPaidAtDesc(Long projectId); @Query("select coalesce(sum(p.amount),0) from Payment p where p.project.id=:projectId") BigDecimal totalForProject(@Param("projectId") Long projectId); }
