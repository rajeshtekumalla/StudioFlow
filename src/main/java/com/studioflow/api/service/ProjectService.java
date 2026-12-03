package com.studioflow.api.service;
import com.studioflow.api.dto.*; import com.studioflow.api.entity.*; import com.studioflow.api.exception.*; import com.studioflow.api.mapper.ProjectMapper; import com.studioflow.api.repository.ProjectRepository; import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.*;
@Service @Transactional public class ProjectService {
 private static final Set<String> SORT_FIELDS=Set.of("createdAt","projectName","startDate","expectedEndDate","estimatedBudget");
 private final ProjectRepository projects; private final ClientService clients; private final ProjectMapper mapper;
 public ProjectService(ProjectRepository projects,ClientService clients,ProjectMapper mapper){this.projects=projects;this.clients=clients;this.mapper=mapper;}
 public ProjectResponseDTO create(ProjectRequestDTO d){validate(d);Project p=new Project();p.setClient(clients.require(d.clientId()));mapper.update(p,d);return mapper.toResponse(projects.save(p));}
 public ProjectResponseDTO update(Long id,ProjectRequestDTO d){validate(d);Project p=require(id);p.setClient(clients.require(d.clientId()));mapper.update(p,d);return mapper.toResponse(projects.save(p));}
 public void validate(ProjectRequestDTO d){if(d.estimatedBudget()!=null&&d.estimatedBudget().signum()<0)throw new InvalidProjectDataException("Estimated budget cannot be negative");if(d.startDate()!=null&&d.expectedEndDate()!=null&&d.expectedEndDate().isBefore(d.startDate()))throw new InvalidProjectDataException("Expected end date cannot be earlier than start date");}
 @Transactional(readOnly=true) public ProjectResponseDTO findById(Long id){return mapper.toResponse(require(id));}
 @Transactional(readOnly=true) public Page<ProjectResponseDTO> findAll(int page,int size,String sortBy,String direction){return query(null,null,null,page,size,sortBy,direction);}
 @Transactional(readOnly=true) public Page<ProjectResponseDTO> byStatus(ProjectStatus s,int page,int size,String sortBy,String direction){return query(s,null,null,page,size,sortBy,direction);}
 @Transactional(readOnly=true) public Page<ProjectResponseDTO> byType(ProjectType t,int page,int size,String sortBy,String direction){return query(null,t,null,page,size,sortBy,direction);}
 @Transactional(readOnly=true) public Page<ProjectResponseDTO> search(String name,int page,int size,String sortBy,String direction){return query(null,null,name,page,size,sortBy,direction);}
 @Transactional(readOnly=true) public Page<ProjectResponseDTO> byClient(Long id,int page,int size,String sortBy,String direction){clients.require(id);return query(null,null,null,id,page,size,sortBy,direction);}
 @Transactional(readOnly=true) public List<ProjectResponseDTO> listByClient(Long id){clients.require(id);return projects.findByClientIdOrderByCreatedAtDesc(id).stream().map(mapper::toResponse).toList();}
 private Page<ProjectResponseDTO> query(ProjectStatus s,ProjectType t,String name,int page,int size,String sortBy,String direction){return query(s,t,name,null,page,size,sortBy,direction);}
 private Page<ProjectResponseDTO> query(ProjectStatus s,ProjectType t,String name,Long clientId,int page,int size,String sortBy,String direction){if(page<0||size<1||size>100)throw new IllegalArgumentException("Page must be >= 0 and size must be between 1 and 100");if(!SORT_FIELDS.contains(sortBy))throw new IllegalArgumentException("sortBy must be one of: "+SORT_FIELDS);Sort.Direction order;try{order=Sort.Direction.fromString(direction);}catch(Exception e){throw new IllegalArgumentException("direction must be 'asc' or 'desc'");}Pageable pageable=PageRequest.of(page,size,Sort.by(order,sortBy));Page<Project> result=clientId!=null?projects.findByClientId(clientId,pageable):s!=null?projects.findByProjectStatus(s,pageable):t!=null?projects.findByProjectType(t,pageable):name!=null?projects.findByProjectNameContainingIgnoreCase(name,pageable):projects.findAll(pageable);return result.map(mapper::toResponse);}
 public void delete(Long id){projects.delete(require(id));}
 private Project require(Long id){return projects.findById(id).orElseThrow(()->new ResourceNotFoundException("Project with id '"+id+"' was not found"));}
 public Project requireEntity(Long id){return require(id);}
 public Project requireEntityForUpdate(Long id){return projects.findByIdForUpdate(id).orElseThrow(()->new ResourceNotFoundException("Project with id '"+id+"' was not found"));}
}
