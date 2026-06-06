package breakingns.hackathon.service;

import breakingns.hackathon.model.Institucion;
import breakingns.hackathon.repository.InstitucionJpaRepository;
import breakingns.hackathon.repository.InstitucionRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@Service
public class InstitucionServiceImpl implements InstitucionService {
    private final InstitucionJpaRepository jpaRepo;
    // keep legacy in-memory repo available for tests if needed
    private final InstitucionRepository memoryRepo = new InstitucionRepository();

    @Autowired
    public InstitucionServiceImpl(InstitucionJpaRepository jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    @Override
    public List<Institucion> findAll() {
        return jpaRepo.findAll();
    }

    @Override
    public Optional<Institucion> findById(Long id) {
        return jpaRepo.findById(id);
    }

    @Override
    public Institucion save(Institucion institucion) {
        return jpaRepo.save(institucion);
    }

    @Override
    public List<Institucion> saveAll(List<Institucion> instituciones) {
        return jpaRepo.saveAll(instituciones);
    }

    @Override
    public Institucion update(Long id, Institucion institucion) {
        Optional<Institucion> existing = jpaRepo.findById(id);
        if (existing.isEmpty()) return null;
        Institucion ex = existing.get();
        ex.setNombre(institucion.getNombre());
        ex.setTipo(institucion.getTipo());
        ex.setDescripcion(institucion.getDescripcion());
        ex.setOfertas(institucion.getOfertas());
        ex.setLogoPath(institucion.getLogoPath());
        return jpaRepo.save(ex);
    }

    @Override
    public void delete(Long id) {
        jpaRepo.deleteById(id);
    }

    @Override
    public List<Institucion> findByCarreraId(Long carreraId) {
        // use jpa for basic retrieval; legacy memoryRepo has a helper that filters offers
        return memoryRepo.findInstitucionesByCarreraId(carreraId);
    }
}
