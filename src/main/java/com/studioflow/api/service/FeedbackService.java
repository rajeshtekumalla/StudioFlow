package com.studioflow.api.service;
import com.studioflow.api.dto.*; import com.studioflow.api.entity.ClientFeedback; import com.studioflow.api.repository.ClientFeedbackRepository; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service @Transactional public class FeedbackService {
 private final ClientFeedbackRepository feedback; private final ProjectService projects;
 public FeedbackService(ClientFeedbackRepository feedback,ProjectService projects){this.feedback=feedback;this.projects=projects;}
 public FeedbackResponseDTO add(Long projectId,FeedbackRequestDTO d){ClientFeedback f=new ClientFeedback();f.setProject(projects.requireEntity(projectId));f.setRating(d.rating());f.setComment(d.comment());return response(feedback.save(f));}
 @Transactional(readOnly=true) public List<FeedbackResponseDTO> list(Long projectId){projects.requireEntity(projectId);return feedback.findByProjectIdOrderByCreatedAtDesc(projectId).stream().map(FeedbackService::response).toList();}
 private static FeedbackResponseDTO response(ClientFeedback x){return new FeedbackResponseDTO(x.getId(),x.getProject().getId(),x.getRating(),x.getComment(),x.getCreatedAt());}
}
