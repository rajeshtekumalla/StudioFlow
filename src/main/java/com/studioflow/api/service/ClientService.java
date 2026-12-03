package com.studioflow.api.service;
import com.studioflow.api.dto.*; import com.studioflow.api.entity.Client; import com.studioflow.api.exception.*; import com.studioflow.api.mapper.ClientMapper; import com.studioflow.api.repository.*; import org.springframework.dao.DataIntegrityViolationException; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service @Transactional public class ClientService {
 private final ClientRepository clients; private final ProjectRepository projects; private final ClientMapper mapper;
 public ClientService(ClientRepository clients,ProjectRepository projects,ClientMapper mapper){this.clients=clients;this.projects=projects;this.mapper=mapper;}
 public ClientResponseDTO create(ClientRequestDTO request){String email=request.email().trim();if(clients.existsByEmailIgnoreCase(email))throw new DuplicateEmailException(email);try{return mapper.toResponse(clients.save(mapper.toEntity(request)));}catch(DataIntegrityViolationException ex){throw new DuplicateEmailException(email);}}
 @Transactional(readOnly=true) public List<ClientResponseDTO> findAll(){return clients.findAll().stream().map(mapper::toResponse).toList();}
 @Transactional(readOnly=true) public ClientResponseDTO findById(Long id){return mapper.toResponse(require(id));}
 @Transactional(readOnly=true) public List<ClientResponseDTO> search(String name){if(name==null||name.isBlank())throw new IllegalArgumentException("Search name must not be blank");return clients.searchByName(name.trim()).stream().map(mapper::toResponse).toList();}
 public ClientResponseDTO update(Long id,ClientRequestDTO request){Client c=require(id);String email=request.email().trim();if(clients.existsByEmailIgnoreCaseAndIdNot(email,id))throw new DuplicateEmailException(email);mapper.update(c,request);try{return mapper.toResponse(clients.save(c));}catch(DataIntegrityViolationException ex){throw new DuplicateEmailException(email);}}
 public void delete(Long id){Client c=require(id);if(projects.existsByClientId(id))throw new ClientHasProjectsException(id);clients.delete(c);}
 public Client require(Long id){return clients.findById(id).orElseThrow(()->new ResourceNotFoundException("Client with id '"+id+"' was not found"));}
}
