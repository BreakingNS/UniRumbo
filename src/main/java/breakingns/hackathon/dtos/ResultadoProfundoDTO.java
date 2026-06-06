package breakingns.hackathon.dtos;

import java.util.List;

public class ResultadoProfundoDTO {
    public static class Item {
        private String carreraId;
        private String nombre;
        private double porcentaje;
        private double distancia;
        private String descripcion;
        private Integer duracionMeses;

        public Item() {}

        public Item(String carreraId, String nombre, double porcentaje, double distancia, String descripcion, Integer duracionMeses) {
            this.carreraId = carreraId;
            this.nombre = nombre;
            this.porcentaje = porcentaje;
            this.distancia = distancia;
            this.descripcion = descripcion;
            this.duracionMeses = duracionMeses;
        }

        public String getCarreraId() { return carreraId; }
        public void setCarreraId(String carreraId) { this.carreraId = carreraId; }

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public double getPorcentaje() { return porcentaje; }
        public void setPorcentaje(double porcentaje) { this.porcentaje = porcentaje; }

        public double getDistancia() { return distancia; }
        public void setDistancia(double distancia) { this.distancia = distancia; }

        public String getDescripcion() { return descripcion; }
        public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

        public Integer getDuracionMeses() { return duracionMeses; }
        public void setDuracionMeses(Integer duracionMeses) { this.duracionMeses = duracionMeses; }
    }

    private List<Item> top5;

    public ResultadoProfundoDTO() {}

    public ResultadoProfundoDTO(List<Item> top5) { this.top5 = top5; }

    public List<Item> getTop5() { return top5; }
    public void setTop5(List<Item> top5) { this.top5 = top5; }
}
