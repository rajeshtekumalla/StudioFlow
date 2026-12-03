package com.studioflow.api.service;

import com.studioflow.api.dto.ClientRequestDTO;
import com.studioflow.api.entity.Client;
import com.studioflow.api.exception.ClientHasProjectsException;
import com.studioflow.api.exception.DuplicateEmailException;
import com.studioflow.api.exception.ResourceNotFoundException;
import com.studioflow.api.mapper.ClientMapper;
import com.studioflow.api.repository.ClientRepository;
import com.studioflow.api.repository.ProjectRepository;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ClientServiceTest {
 private final ClientRepository clients=mock(ClientRepository.class);
 private final ProjectRepository projects=mock(ProjectRepository.class);
 private final ClientService service=new ClientService(clients,projects,new ClientMapper());
 @Test void rejectsDuplicateEmail(){when(clients.existsByEmailIgnoreCase("a@example.com")).thenReturn(true);assertThrows(DuplicateEmailException.class,()->service.create(new ClientRequestDTO("A","a@example.com","1",null)));}
 @Test void reportsMissingClient(){when(clients.findById(10L)).thenReturn(Optional.empty());assertThrows(ResourceNotFoundException.class,()->service.findById(10L));}
 @Test void preventsDeletingClientWithProjects(){Client c=new ClientMapper().toEntity(new ClientRequestDTO("A","a@example.com","1",null));when(clients.findById(7L)).thenReturn(Optional.of(c));when(projects.existsByClientId(7L)).thenReturn(true);assertThrows(ClientHasProjectsException.class,()->service.delete(7L));verify(clients,never()).delete(any(Client.class));}
}
