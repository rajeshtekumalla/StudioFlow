package com.studioflow.api.service;
import com.studioflow.api.dto.*; import com.studioflow.api.entity.*; import com.studioflow.api.exception.InvalidBusinessDataException; import com.studioflow.api.repository.ExpenseRepository; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.math.BigDecimal; import java.util.List;
@Service @Transactional public class ExpenseService {
 private final ExpenseRepository expenses; private final ProjectService projects;
 public ExpenseService(ExpenseRepository expenses,ProjectService projects){this.expenses=expenses;this.projects=projects;}
 public ExpenseResponseDTO add(Long projectId,ExpenseRequestDTO d){Project p=projects.requireEntityForUpdate(projectId);BigDecimal budget=p.getEstimatedBudget();if(budget==null)throw new InvalidBusinessDataException("Set a project budget before recording expenses");if(expenses.totalForProject(projectId).add(d.amount()).compareTo(budget)>0)throw new InvalidBusinessDataException("Expense would exceed the project budget");Expense x=new Expense();x.setProject(p);x.setAmount(d.amount());x.setCategory(d.category().trim());x.setSpentAt(d.spentAt());x.setNote(d.note());return response(expenses.save(x));}
 @Transactional(readOnly=true) public List<ExpenseResponseDTO> list(Long projectId){projects.requireEntity(projectId);return expenses.findByProjectIdOrderBySpentAtDesc(projectId).stream().map(ExpenseService::response).toList();}
 private static ExpenseResponseDTO response(Expense x){return new ExpenseResponseDTO(x.getId(),x.getProject().getId(),x.getAmount(),x.getCategory(),x.getSpentAt(),x.getNote());}
}
