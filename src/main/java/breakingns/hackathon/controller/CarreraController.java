package breakingns.hackathon.controller;

import breakingns.hackathon.model.Carrera;
import breakingns.hackathon.service.CarreraService;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carreras")
public class CarreraController {
    private final CarreraService service;

    public CarreraController(CarreraService service) {
        this.service = service;
    }

    @GetMapping
    public List<Carrera> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Carrera> get(@PathVariable Long id) {
        return service.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Carrera> create(@RequestBody Carrera carrera) {
        Carrera saved = service.save(carrera);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PostMapping("/batch")
    public ResponseEntity<List<Carrera>> createBatch(@RequestBody List<Carrera> carreras) {
        List<Carrera> saved = service.saveAll(carreras);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Carrera> update(@PathVariable Long id, @RequestBody Carrera carrera) {
        return service.findById(id).map(existing -> {
            carrera.setId(id);
            Carrera updated = service.save(carrera);
            return ResponseEntity.ok(updated);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
