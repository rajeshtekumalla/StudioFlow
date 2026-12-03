package com.studioflow.api.mapper;
import com.studioflow.api.dto.*; import com.studioflow.api.entity.Client; import org.springframework.stereotype.Component;
@Component public class ClientMapper {
 public Client toEntity(ClientRequestDTO d){var e=new Client();update(e,d);return e;}
 public void update(Client e,ClientRequestDTO d){e.setFullName(d.fullName().trim());e.setEmail(d.email().trim().toLowerCase());e.setPhoneNumber(d.phoneNumber().trim());e.setAddress(d.address()==null?null:d.address().trim());}
 public ClientResponseDTO toResponse(Client e){return new ClientResponseDTO(e.getId(),e.getFullName(),e.getEmail(),e.getPhoneNumber(),e.getAddress(),e.getCreatedAt(),e.getUpdatedAt());}
}
