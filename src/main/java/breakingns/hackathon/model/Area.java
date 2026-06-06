package breakingns.hackathon.model;

public enum Area {
    TECNICA("Técnica"),
    CREATIVA("Creativa"),
    SOCIAL("Social");

    private final String display;

    Area(String display) { this.display = display; }

    public String getDisplay() { return display; }
}
