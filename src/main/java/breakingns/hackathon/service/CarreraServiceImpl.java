package breakingns.hackathon.service;

import breakingns.hackathon.model.Carrera;
import breakingns.hackathon.repository.CarreraJpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CarreraServiceImpl implements CarreraService {
    private final CarreraJpaRepository repo;

    public CarreraServiceImpl(CarreraJpaRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Carrera> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<Carrera> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Carrera save(Carrera carrera) {
        sanitize(carrera);
        return repo.save(carrera);
    }

    @Override
    public List<Carrera> saveAll(List<Carrera> carreras) {
        for (Carrera c : carreras) sanitize(c);
        return repo.saveAll(carreras);
    }

    private void sanitize(Carrera c) {
        if (c == null) return;
        if (c.getDuracionMeses() == null) c.setDuracionMeses(0);
        if (c.getNombre() == null) c.setNombre("");
        if (c.getDescripcion() == null) c.setDescripcion("");
        if (c.getModalidades() == null) c.setModalidades(java.util.Collections.emptyList());
        if (c.getHabilidadesClave() == null) c.setHabilidadesClave(java.util.Collections.emptyList());
        if (c.getCarrerasRelacionadas() == null) c.setCarrerasRelacionadas(java.util.Collections.emptyList());
        if (c.getSalarioMedio() == null) c.setSalarioMedio(0.0);
        if (c.getArea() == null) c.setArea(breakingns.hackathon.model.Area.TECNICA);
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
