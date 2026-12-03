package com.studioflow.api.service;
import com.studioflow.api.dto.*; import com.studioflow.api.entity.*; import com.studioflow.api.exception.*; import com.studioflow.api.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.math.BigDecimal; import java.util.List;
@Service @Transactional public class PaymentService {
 private final PaymentRepository payments; private final ExpenseRepository expenses; private final ProjectService projects;
 public PaymentService(PaymentRepository payments,ExpenseRepository expenses,ProjectService projects){this.payments=payments;this.expenses=expenses;this.projects=projects;}
 public PaymentResponseDTO add(Long projectId,PaymentRequestDTO d){Project p=projects.requireEntityForUpdate(projectId);BigDecimal budget=p.getEstimatedBudget();if(budget==null)throw new InvalidBusinessDataException("Set a project budget before recording payments");BigDecimal total=payments.totalForProject(projectId);if(total.add(d.amount()).compareTo(budget)>0)throw new InvalidBusinessDataException("Payment would exceed the project budget");Payment x=new Payment();x.setProject(p);x.setAmount(d.amount());x.setPaidAt(d.paidAt());x.setNote(d.note());return response(payments.save(x));}
 @Transactional(readOnly=true) public List<PaymentResponseDTO> list(Long projectId){projects.requireEntity(projectId);return payments.findByProjectIdOrderByPaidAtDesc(projectId).stream().map(PaymentService::response).toList();}
 @Transactional(readOnly=true) public ProjectFinancialSummaryDTO summary(Long projectId){Project p=projects.requireEntity(projectId);BigDecimal budget=zero(p.getEstimatedBudget()),paid=payments.totalForProject(projectId),spent=expenses.totalForProject(projectId);return new ProjectFinancialSummaryDTO(projectId,p.getEstimatedBudget(),paid,budget.subtract(paid).max(BigDecimal.ZERO),spent,budget.subtract(spent).max(BigDecimal.ZERO));}
 private static BigDecimal zero(BigDecimal n){return n==null?BigDecimal.ZERO:n;}
 private static PaymentResponseDTO response(Payment x){return new PaymentResponseDTO(x.getId(),x.getProject().getId(),x.getAmount(),x.getPaidAt(),x.getNote());}
}
