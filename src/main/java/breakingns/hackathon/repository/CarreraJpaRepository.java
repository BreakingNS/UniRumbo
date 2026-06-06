package breakingns.hackathon.repository;

import breakingns.hackathon.model.Carrera;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarreraJpaRepository extends JpaRepository<Carrera, Long> {
}
