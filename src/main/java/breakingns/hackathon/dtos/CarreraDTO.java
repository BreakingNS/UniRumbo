package breakingns.hackathon.dtos;

import java.util.List;

public class CarreraDTO {
    private String id;
    private String nombre;
    private String descripcion;
    private Integer duracionMeses;
    private List<String> habilidadesClave;

    public CarreraDTO() {}

    public CarreraDTO(String id, String nombre, String descripcion, Integer duracionMeses, List<String> habilidadesClave) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.duracionMeses = duracionMeses;
        this.habilidadesClave = habilidadesClave;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Integer getDuracionMeses() { return duracionMeses; }
    public void setDuracionMeses(Integer duracionMeses) { this.duracionMeses = duracionMeses; }

    public List<String> getHabilidadesClave() { return habilidadesClave; }
    public void setHabilidadesClave(List<String> habilidadesClave) { this.habilidadesClave = habilidadesClave; }
}
