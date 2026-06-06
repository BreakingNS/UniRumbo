package breakingns.hackathon.repository;

import breakingns.hackathon.model.OfertaCarrera;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OfertaCarreraJpaRepository extends JpaRepository<OfertaCarrera, Long> {
}
