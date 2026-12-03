package com.studioflow.api.repository;
import com.studioflow.api.entity.Expense; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import java.math.BigDecimal; import java.util.List;
public interface ExpenseRepository extends JpaRepository<Expense,Long> { List<Expense> findByProjectIdOrderBySpentAtDesc(Long projectId); @Query("select coalesce(sum(e.amount),0) from Expense e where e.project.id=:projectId") BigDecimal totalForProject(@Param("projectId") Long projectId); }
