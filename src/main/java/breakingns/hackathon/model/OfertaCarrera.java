package breakingns.hackathon.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "ofertas_carrera")
public class OfertaCarrera {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long carreraId;
    private String nombreOficial; // nombre de la carrera en esta institucion

    @Column(length = 2000)
    private String descripcionPlan; // breve descripción de plan o diferencia

    private Integer duracionMesesLocal; // si difiere de la Carrera base
    private String modalidadLocal; // Presencial / Online / Híbrida

    @ElementCollection
    private List<String> correlativas; // materias correlativas o requisitos

    private Boolean acreditacion; // si tiene validez o acreditacion especial
    private String ubicacion; // campus / sede
    private String urlPlan; // link al plan de estudios
    private String notaDiferencias; // observaciones libres

    @ManyToOne
    @JoinColumn(name = "institucion_id")
    @JsonIgnoreProperties({"tipo", "descripcion", "ofertas"})
    private Institucion institucion;

    public OfertaCarrera() {}

    public OfertaCarrera(Long carreraId, String nombreOficial, String descripcionPlan, Integer duracionMesesLocal, String modalidadLocal, List<String> correlativas, Boolean acreditacion, String ubicacion, String urlPlan, String notaDiferencias) {
        this.carreraId = carreraId;
        this.nombreOficial = nombreOficial;
        this.descripcionPlan = descripcionPlan;
        this.duracionMesesLocal = duracionMesesLocal;
        this.modalidadLocal = modalidadLocal;
        this.correlativas = correlativas;
        this.acreditacion = acreditacion;
        this.ubicacion = ubicacion;
        this.urlPlan = urlPlan;
        this.notaDiferencias = notaDiferencias;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCarreraId() { return carreraId; }
    public void setCarreraId(Long carreraId) { this.carreraId = carreraId; }

    public String getNombreOficial() { return nombreOficial; }
    public void setNombreOficial(String nombreOficial) { this.nombreOficial = nombreOficial; }

    public String getDescripcionPlan() { return descripcionPlan; }
    public void setDescripcionPlan(String descripcionPlan) { this.descripcionPlan = descripcionPlan; }

    public Integer getDuracionMesesLocal() { return duracionMesesLocal; }
    public void setDuracionMesesLocal(Integer duracionMesesLocal) { this.duracionMesesLocal = duracionMesesLocal; }

    public String getModalidadLocal() { return modalidadLocal; }
    public void setModalidadLocal(String modalidadLocal) { this.modalidadLocal = modalidadLocal; }

    public List<String> getCorrelativas() { return correlativas; }
    public void setCorrelativas(List<String> correlativas) { this.correlativas = correlativas; }

    public Boolean getAcreditacion() { return acreditacion; }
    public void setAcreditacion(Boolean acreditacion) { this.acreditacion = acreditacion; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public String getUrlPlan() { return urlPlan; }
    public void setUrlPlan(String urlPlan) { this.urlPlan = urlPlan; }

    public String getNotaDiferencias() { return notaDiferencias; }
    public void setNotaDiferencias(String notaDiferencias) { this.notaDiferencias = notaDiferencias; }

    public Institucion getInstitucion() { return institucion; }
    public void setInstitucion(Institucion institucion) { this.institucion = institucion; }
}