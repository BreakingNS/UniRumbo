package breakingns.hackathon.repository;

import breakingns.hackathon.model.Pregunta;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class PreguntaRepository {
    private final Map<Long, Pregunta> store = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public PreguntaRepository() {}

    public Pregunta save(Pregunta pregunta) {
        if (pregunta.getId() == null) {
            pregunta.setId(counter.getAndIncrement());
        }
        store.put(pregunta.getId(), pregunta);
        return pregunta;
    }

    public List<Pregunta> findAll() { return new ArrayList<>(store.values()); }

    public Optional<Pregunta> findById(Long id) { return Optional.ofNullable(store.get(id)); }

    public List<Pregunta> findByTipo(String tipo) {
        // método legacy: buscar por tipo (se reemplaza por findByEsBase)
        return store.values().stream().filter(p -> {
            if (p == null) return false;
            // intentar mapear legacy: si tipo == "BASE" -> esBase true
            if ("BASE".equals(tipo)) return p.isEsBase();
            if ("DEEP".equals(tipo)) return !p.isEsBase();
            return false;
        }).collect(Collectors.toList());
    }

    public List<Pregunta> findByAreaId(String areaId) {
        return store.values().stream().filter(p -> areaId != null && areaId.equals(p.getAreaId())).collect(Collectors.toList());
    }

    public void saveAll(List<Pregunta> preguntas) { for (Pregunta p : preguntas) save(p); }

    public void clear() { store.clear(); }
}
