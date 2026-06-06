package breakingns.hackathon.dtos;

public class PreguntaDTO {
    private String id;
    private String texto;
    private String[] opciones;

    public PreguntaDTO() {}

    public PreguntaDTO(String id, String texto, String[] opciones) {
        this.id = id;
        this.texto = texto;
        this.opciones = opciones;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public String[] getOpciones() { return opciones; }
    public void setOpciones(String[] opciones) { this.opciones = opciones; }
}
