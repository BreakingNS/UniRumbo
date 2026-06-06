package breakingns.hackathon.repository;

import breakingns.hackathon.model.Institucion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstitucionJpaRepository extends JpaRepository<Institucion, Long> {
}
