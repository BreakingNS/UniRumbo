package breakingns.hackathon.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.util.List;

@Entity
@Table(name = "opciones")
public class Opcion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String texto;

    @ElementCollection
    @CollectionTable(name = "opcion_vector", joinColumns = @JoinColumn(name = "opcion_id"))
    @Column(name = "valor")
    private List<Double> vectorAfinidad; // lista que representa afinidad por áreas/carreras

    @ManyToOne
    @JoinColumn(name = "pregunta_id")
    private Pregunta pregunta;

    public Opcion() {}

    public Opcion(String texto, List<Double> vectorAfinidad) {
        this.texto = texto;
        this.vectorAfinidad = vectorAfinidad;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public List<Double> getVectorAfinidad() { return vectorAfinidad; }
    public void setVectorAfinidad(List<Double> vectorAfinidad) { this.vectorAfinidad = vectorAfinidad; }

    public Pregunta getPregunta() { return pregunta; }
    public void setPregunta(Pregunta pregunta) { this.pregunta = pregunta; }
}
