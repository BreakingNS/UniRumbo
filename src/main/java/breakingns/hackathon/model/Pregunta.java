package breakingns.hackathon.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import java.util.List;

@Entity
@Table(name = "preguntas")
public class Pregunta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String texto;

    @OneToMany(mappedBy = "pregunta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Opcion> opciones;

    private boolean esBase; // true = base (sin areaId), false = deep (con areaId)
    private String areaId; // opcional, id del area si aplica cuando esBase == false

    public Pregunta() {}

    public Pregunta(Long id, String texto, List<Opcion> opciones, boolean esBase, String areaId) {
        this.id = id;
        this.texto = texto;
        this.opciones = opciones;
        this.esBase = esBase;
        this.areaId = areaId;
        if (this.opciones != null) {
            for (Opcion o : this.opciones) o.setPregunta(this);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public List<Opcion> getOpciones() { return opciones; }
    public void setOpciones(List<Opcion> opciones) {
        this.opciones = opciones;
        if (this.opciones != null) {
            for (Opcion o : this.opciones) o.setPregunta(this);
        }
    }

    public boolean isEsBase() { return esBase; }
    public void setEsBase(boolean esBase) { this.esBase = esBase; }

    public String getAreaId() { return areaId; }
    public void setAreaId(String areaId) { this.areaId = areaId; }
}
