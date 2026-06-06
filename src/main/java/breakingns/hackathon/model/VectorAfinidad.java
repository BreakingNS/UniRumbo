package breakingns.hackathon.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import java.util.List;

@Embeddable
public class VectorAfinidad {
    @ElementCollection
    private List<Double> valores;

    public VectorAfinidad() {}

    public VectorAfinidad(List<Double> valores) { this.valores = valores; }

    public List<Double> getValores() { return valores; }
    public void setValores(List<Double> valores) { this.valores = valores; }

    public int longitud() { return valores == null ? 0 : valores.size(); }
}
