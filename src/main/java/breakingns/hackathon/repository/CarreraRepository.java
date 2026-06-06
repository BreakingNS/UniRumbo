package breakingns.hackathon.repository;

import breakingns.hackathon.model.Carrera;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class CarreraRepository {
    private final Map<Long, Carrera> store = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public CarreraRepository() {
    }

    public Carrera save(Carrera carrera) {
        if (carrera.getId() == null) {
            carrera.setId(counter.getAndIncrement());
        }
        store.put(carrera.getId(), carrera);
        return carrera;
    }

    public List<Carrera> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Carrera> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public void saveAll(List<Carrera> carreras) { for (Carrera c : carreras) save(c); }

    public void clear() { store.clear(); }
}
