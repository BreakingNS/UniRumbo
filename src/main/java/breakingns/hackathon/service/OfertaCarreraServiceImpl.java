package breakingns.hackathon.service;

import breakingns.hackathon.model.Institucion;
import breakingns.hackathon.model.OfertaCarrera;
import breakingns.hackathon.repository.InstitucionJpaRepository;
import breakingns.hackathon.repository.OfertaCarreraJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OfertaCarreraServiceImpl implements OfertaCarreraService {

    private final OfertaCarreraJpaRepository ofertaRepo;
    private final InstitucionJpaRepository institucionRepo;

    @Autowired
    public OfertaCarreraServiceImpl(OfertaCarreraJpaRepository ofertaRepo, InstitucionJpaRepository institucionRepo) {
        this.ofertaRepo = ofertaRepo;
        this.institucionRepo = institucionRepo;
    }

    @Override
    public List<OfertaCarrera> findAll() { return ofertaRepo.findAll(); }

    @Override
    public Optional<OfertaCarrera> findById(Long id) { return ofertaRepo.findById(id); }

    @Override
    public OfertaCarrera save(OfertaCarrera oferta) {
        // if an institucion id is provided, attach managed entity
        if (oferta.getInstitucion() != null && oferta.getInstitucion().getId() != null) {
            Optional<Institucion> inst = institucionRepo.findById(oferta.getInstitucion().getId());
            inst.ifPresent(oferta::setInstitucion);
        }
        return ofertaRepo.save(oferta);
    }

    @Override
    public List<OfertaCarrera> saveAll(List<OfertaCarrera> ofertas) {
        for (OfertaCarrera o : ofertas) {
            if (o.getInstitucion() != null && o.getInstitucion().getId() != null) {
                Optional<Institucion> inst = institucionRepo.findById(o.getInstitucion().getId());
                inst.ifPresent(o::setInstitucion);
            }
        }
        return ofertaRepo.saveAll(ofertas);
    }

    @Override
    public OfertaCarrera update(Long id, OfertaCarrera oferta) {
        Optional<OfertaCarrera> ex = ofertaRepo.findById(id);
        if (ex.isEmpty()) return null;
        OfertaCarrera e = ex.get();
        e.setCarreraId(oferta.getCarreraId());
        e.setNombreOficial(oferta.getNombreOficial());
        e.setDescripcionPlan(oferta.getDescripcionPlan());
        e.setDuracionMesesLocal(oferta.getDuracionMesesLocal());
        e.setModalidadLocal(oferta.getModalidadLocal());
        e.setCorrelativas(oferta.getCorrelativas());
        e.setAcreditacion(oferta.getAcreditacion());
        e.setUbicacion(oferta.getUbicacion());
        e.setUrlPlan(oferta.getUrlPlan());
        e.setNotaDiferencias(oferta.getNotaDiferencias());
        if (oferta.getInstitucion() != null && oferta.getInstitucion().getId() != null) {
            institucionRepo.findById(oferta.getInstitucion().getId()).ifPresent(e::setInstitucion);
        }
        return ofertaRepo.save(e);
    }

    @Override
    public void delete(Long id) { ofertaRepo.deleteById(id); }
}
