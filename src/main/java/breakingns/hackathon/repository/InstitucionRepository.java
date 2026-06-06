package breakingns.hackathon.repository;

import breakingns.hackathon.model.Institucion;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InstitucionRepository {
    private final Map<Long, Institucion> store = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public Institucion save(Institucion institucion) {
        if (institucion.getId() == null) institucion.setId(counter.getAndIncrement());
        store.put(institucion.getId(), institucion);
        return institucion;
    }

    public List<Institucion> findAll() { return new ArrayList<>(store.values()); }

    public Optional<Institucion> findById(Long id) { return Optional.ofNullable(store.get(id)); }

    public void saveAll(List<Institucion> list) { for (Institucion i : list) save(i); }

    public void clear() { store.clear(); }

    public List<Institucion> findInstitucionesByCarreraId(Long carreraId) {
        List<Institucion> out = new ArrayList<>();
        for (Institucion inst : store.values()) {
            if (inst.getOfertas() == null) continue;
            List<breakingns.hackathon.model.OfertaCarrera> matches = new ArrayList<>();
            for (breakingns.hackathon.model.OfertaCarrera oferta : inst.getOfertas()) {
                if (oferta != null && carreraId != null && carreraId.equals(oferta.getCarreraId())) {
                    matches.add(oferta);
                }
            }
            if (!matches.isEmpty()) {
                // devolver copia ligera de la institución con solo las ofertas que coinciden
                Institucion copia = new Institucion(inst.getId(), inst.getNombre(), inst.getTipo(), inst.getDescripcion(), matches, inst.getLogoPath());
                out.add(copia);
            }
        }
        return out;
    }
}
