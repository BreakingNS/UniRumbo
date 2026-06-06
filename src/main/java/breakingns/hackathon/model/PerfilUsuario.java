package breakingns.hackathon.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.Column;
import java.time.Instant;
import java.util.Map;

@Entity
@Table(name = "perfiles_usuario")
public class PerfilUsuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSesion;

    private Instant creadoEn;

    @ElementCollection
    @CollectionTable(name = "perfil_respuestas", joinColumns = @JoinColumn(name = "perfil_id"))
    @MapKeyColumn(name = "pregunta_id")
    @Column(name = "opcion_index")
    private Map<String, Integer> respuestas; // preguntaId -> opcionIndex

    public PerfilUsuario() {}

    public PerfilUsuario(Long idSesion, Instant creadoEn, Map<String, Integer> respuestas) {
        this.idSesion = idSesion;
        this.creadoEn = creadoEn;
        this.respuestas = respuestas;
    }

    public Long getIdSesion() { return idSesion; }
    public void setIdSesion(Long idSesion) { this.idSesion = idSesion; }

    public Instant getCreadoEn() { return creadoEn; }
    public void setCreadoEn(Instant creadoEn) { this.creadoEn = creadoEn; }

    public Map<String, Integer> getRespuestas() { return respuestas; }
    public void setRespuestas(Map<String, Integer> respuestas) { this.respuestas = respuestas; }
}
