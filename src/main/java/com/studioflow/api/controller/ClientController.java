package com.studioflow.api.controller;
import com.studioflow.api.dto.*; import com.studioflow.api.service.ClientService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/clients") public class ClientController {
 private final ClientService service; public ClientController(ClientService service){this.service=service;}
 @PostMapping public ResponseEntity<ClientResponseDTO> create(@Valid @RequestBody ClientRequestDTO request){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));}
 @GetMapping public List<ClientResponseDTO> all(){return service.findAll();}
 @GetMapping("/{id}") public ClientResponseDTO one(@PathVariable Long id){return service.findById(id);}
 @GetMapping("/search") public List<ClientResponseDTO> search(@RequestParam String name){return service.search(name);}
 @PutMapping("/{id}") public ClientResponseDTO update(@PathVariable Long id,@Valid @RequestBody ClientRequestDTO request){return service.update(id,request);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
}
