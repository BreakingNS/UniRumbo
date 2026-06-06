package breakingns.hackathon.service;

import breakingns.hackathon.model.Institucion;
import java.util.List;
import java.util.Optional;

public interface InstitucionService {
    List<Institucion> findAll();
    Optional<Institucion> findById(Long id);
    Institucion save(Institucion institucion);
    List<Institucion> saveAll(List<Institucion> instituciones);
    Institucion update(Long id, Institucion institucion);
    void delete(Long id);
    List<Institucion> findByCarreraId(Long carreraId);
}
