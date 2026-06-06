package breakingns.hackathon.controller;

import breakingns.hackathon.model.OfertaCarrera;
import breakingns.hackathon.service.OfertaCarreraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ofertas")
public class OfertaCarreraController {

    private final OfertaCarreraService service;

    @Autowired
    public OfertaCarreraController(OfertaCarreraService service) { this.service = service; }

    @GetMapping
    public List<OfertaCarrera> listAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<OfertaCarrera> getById(@PathVariable Long id) {
        return service.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<OfertaCarrera> create(@RequestBody OfertaCarrera oferta) {
        OfertaCarrera saved = service.save(oferta);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PostMapping("/batch")
    public ResponseEntity<List<OfertaCarrera>> createBatch(@RequestBody List<OfertaCarrera> ofertas) {
        List<OfertaCarrera> saved = service.saveAll(ofertas);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OfertaCarrera> update(@PathVariable Long id, @RequestBody OfertaCarrera oferta) {
        OfertaCarrera updated = service.update(id, oferta);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
