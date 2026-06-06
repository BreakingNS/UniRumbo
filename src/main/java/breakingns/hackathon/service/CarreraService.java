package breakingns.hackathon.service;

import breakingns.hackathon.model.Carrera;
import java.util.List;
import java.util.Optional;

public interface CarreraService {
    List<Carrera> findAll();
    Optional<Carrera> findById(Long id);
    Carrera save(Carrera carrera);
    List<Carrera> saveAll(List<Carrera> carreras);
    void deleteById(Long id);
}
