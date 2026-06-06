package breakingns.hackathon.dtos;

import java.util.List;

public class ResultadoRapidoDTO {
    public static class Item {
        private String carreraId;
        private String nombre;
        private double porcentaje;
        private double distancia;

        public Item() {}

        public Item(String carreraId, String nombre, double porcentaje, double distancia) {
            this.carreraId = carreraId;
            this.nombre = nombre;
            this.porcentaje = porcentaje;
            this.distancia = distancia;
        }

        public String getCarreraId() { return carreraId; }
        public void setCarreraId(String carreraId) { this.carreraId = carreraId; }

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public double getPorcentaje() { return porcentaje; }
        public void setPorcentaje(double porcentaje) { this.porcentaje = porcentaje; }

        public double getDistancia() { return distancia; }
        public void setDistancia(double distancia) { this.distancia = distancia; }
    }

    private List<Item> top5;

    public ResultadoRapidoDTO() {}

    public ResultadoRapidoDTO(List<Item> top5) { this.top5 = top5; }

    public List<Item> getTop5() { return top5; }
    public void setTop5(List<Item> top5) { this.top5 = top5; }
}
