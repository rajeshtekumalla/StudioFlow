package com.studioflow.api.controller;
import com.studioflow.api.dto.*; import com.studioflow.api.entity.*; import com.studioflow.api.service.ProjectService; import jakarta.validation.Valid; import org.springframework.data.domain.Page; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/projects") public class ProjectController {
 private final ProjectService service; public ProjectController(ProjectService service){this.service=service;}
 @PostMapping public ResponseEntity<ProjectResponseDTO> create(@Valid @RequestBody ProjectRequestDTO d){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(d));}
 @GetMapping public Page<ProjectResponseDTO> all(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="10") int size,@RequestParam(defaultValue="createdAt") String sortBy,@RequestParam(defaultValue="desc") String direction){return service.findAll(page,size,sortBy,direction);}
 @GetMapping("/{id}") public ProjectResponseDTO one(@PathVariable Long id){return service.findById(id);}
 @GetMapping("/client/{clientId}") public List<ProjectResponseDTO> byClient(@PathVariable Long clientId){return service.listByClient(clientId);}
 @GetMapping("/status/{status}") public Page<ProjectResponseDTO> byStatus(@PathVariable ProjectStatus status,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="10") int size,@RequestParam(defaultValue="createdAt") String sortBy,@RequestParam(defaultValue="desc") String direction){return service.byStatus(status,page,size,sortBy,direction);}
 @GetMapping("/type/{type}") public Page<ProjectResponseDTO> byType(@PathVariable ProjectType type,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="10") int size,@RequestParam(defaultValue="createdAt") String sortBy,@RequestParam(defaultValue="desc") String direction){return service.byType(type,page,size,sortBy,direction);}
 @GetMapping("/search") public Page<ProjectResponseDTO> search(@RequestParam String name,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="10") int size,@RequestParam(defaultValue="createdAt") String sortBy,@RequestParam(defaultValue="desc") String direction){return service.search(name,page,size,sortBy,direction);}
 @PutMapping("/{id}") public ProjectResponseDTO update(@PathVariable Long id,@Valid @RequestBody ProjectRequestDTO d){return service.update(id,d);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
}
