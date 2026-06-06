package breakingns.hackathon.controller;

import breakingns.hackathon.model.Institucion;
import breakingns.hackathon.service.InstitucionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/instituciones")
public class InstitucionController {

    private final InstitucionService service;
    private final ObjectMapper mapper = new ObjectMapper();

    @Autowired
    public InstitucionController(InstitucionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Institucion> listAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Institucion> getById(@PathVariable Long id) {
        return service.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping(consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ResponseEntity<Institucion> create(@RequestPart("institucion") String institucionJson,
                                              @RequestPart(value = "logo", required = false) MultipartFile logo) {
        Institucion institucion;
        try {
            institucion = mapper.readValue(institucionJson, Institucion.class);
        } catch (JsonProcessingException e) {
            return ResponseEntity.badRequest().build();
        }
        try {
            if (logo != null && !logo.isEmpty()) {
                String logoPath = saveLogoFile(logo);
                institucion.setLogoPath(logoPath);
            }
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        Institucion saved = service.save(institucion);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PostMapping("/batch")
    public ResponseEntity<List<Institucion>> createBatch(@RequestBody List<Institucion> instituciones) {
        List<Institucion> saved = service.saveAll(instituciones);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping(value = "/{id}", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ResponseEntity<Institucion> update(@PathVariable Long id,
                                              @RequestPart("institucion") String institucionJson,
                                              @RequestPart(value = "logo", required = false) MultipartFile logo) {
        Institucion institucion;
        try {
            institucion = mapper.readValue(institucionJson, Institucion.class);
        } catch (JsonProcessingException e) {
            return ResponseEntity.badRequest().build();
        }
        try {
            if (logo != null && !logo.isEmpty()) {
                String logoPath = saveLogoFile(logo);
                institucion.setLogoPath(logoPath);
            }
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        Institucion updated = service.update(id, institucion);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/by-carrera/{carreraId}")
    public List<Institucion> byCarrera(@PathVariable Long carreraId) {
        return service.findByCarreraId(carreraId);
    }

    private String saveLogoFile(MultipartFile file) throws IOException {
        String uploadDir = "uploads/instituciones";
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        String original = StringUtils.cleanPath(file.getOriginalFilename());
        String filename = UUID.randomUUID().toString() + "_" + original;
        Path target = uploadPath.resolve(filename);
        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        // return a relative path that can be served later by static resource handler
        return "/" + uploadDir + "/" + filename;
    }
}
