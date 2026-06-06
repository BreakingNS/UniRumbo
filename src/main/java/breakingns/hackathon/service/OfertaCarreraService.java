package breakingns.hackathon.service;

import breakingns.hackathon.model.OfertaCarrera;
import java.util.List;
import java.util.Optional;

public interface OfertaCarreraService {
    List<OfertaCarrera> findAll();
    Optional<OfertaCarrera> findById(Long id);
    OfertaCarrera save(OfertaCarrera oferta);
    List<OfertaCarrera> saveAll(List<OfertaCarrera> ofertas);
    OfertaCarrera update(Long id, OfertaCarrera oferta);
    void delete(Long id);
}
