package breakingns.hackathon.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import breakingns.hackathon.model.Area;
import java.util.List;

@Entity
@Table(name = "carreras")
public class Carrera {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(length = 2000)
    private String descripcion;

    private Integer duracionMeses;

    @ElementCollection
    private List<String> modalidades; // e.g. Presencial, Online

    @ElementCollection
    private List<String> habilidadesClave;

    private Double salarioMedio;

    @ElementCollection
    private List<String> carrerasRelacionadas;

    @Enumerated(EnumType.STRING)
    private Area area;

    public Carrera() {}

    public Carrera(Long id, String nombre, String descripcion, Integer duracionMeses, List<String> modalidades, List<String> habilidadesClave, Double salarioMedio, List<String> carrerasRelacionadas) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.duracionMeses = duracionMeses;
        this.modalidades = modalidades;
        this.habilidadesClave = habilidadesClave;
        this.salarioMedio = salarioMedio;
        this.carrerasRelacionadas = carrerasRelacionadas;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Integer getDuracionMeses() { return duracionMeses; }
    public void setDuracionMeses(Integer duracionMeses) { this.duracionMeses = duracionMeses; }

    public List<String> getModalidades() { return modalidades; }
    public void setModalidades(List<String> modalidades) { this.modalidades = modalidades; }

    public List<String> getHabilidadesClave() { return habilidadesClave; }
    public void setHabilidadesClave(List<String> habilidadesClave) { this.habilidadesClave = habilidadesClave; }

    public Double getSalarioMedio() { return salarioMedio; }
    public void setSalarioMedio(Double salarioMedio) { this.salarioMedio = salarioMedio; }

    public List<String> getCarrerasRelacionadas() { return carrerasRelacionadas; }
    public void setCarrerasRelacionadas(List<String> carrerasRelacionadas) { this.carrerasRelacionadas = carrerasRelacionadas; }

    public Area getArea() { return area; }
    public void setArea(Area area) { this.area = area; }
}
