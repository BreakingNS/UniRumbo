package breakingns.hackathon.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import java.util.List;

@Entity
@Table(name = "instituciones")
public class Institucion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String tipo; // Facultad, Instituto, IES, Formación Profesional

    @Column(length = 2000)
    private String descripcion; // historia / composición

    @OneToMany(mappedBy = "institucion", cascade = CascadeType.ALL)
    private List<OfertaCarrera> ofertas;

    @Column(length = 1024)
    private String logoPath; // ruta o URL al logo

    public Institucion() {}

    public Institucion(Long id, String nombre, String tipo, String descripcion, List<OfertaCarrera> ofertas, String logoPath) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.ofertas = ofertas;
        this.logoPath = logoPath;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public List<OfertaCarrera> getOfertas() { return ofertas; }
    public void setOfertas(List<OfertaCarrera> ofertas) { this.ofertas = ofertas; }

    public String getLogoPath() { return logoPath; }
    public void setLogoPath(String logoPath) { this.logoPath = logoPath; }
}
