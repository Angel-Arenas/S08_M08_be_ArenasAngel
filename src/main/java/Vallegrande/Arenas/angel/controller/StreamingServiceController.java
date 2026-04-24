package Vallegrande.Arenas.angel.controller;

import Vallegrande.Arenas.angel.model.StreamingService;
import Vallegrande.Arenas.angel.repository.StreamingServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/streaming")
@CrossOrigin(origins = "*")
public class StreamingServiceController {

    @Autowired
    private StreamingServiceRepository repository;

    @GetMapping
    public List<StreamingService> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StreamingService> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public StreamingService create(@RequestBody StreamingService streaming) {
        return repository.save(streaming);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StreamingService> update(@PathVariable Long id, @RequestBody StreamingService streaming) {
        return repository.findById(id).map(existing -> {
            streaming.setId(id);
            return ResponseEntity.ok(repository.save(streaming));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}