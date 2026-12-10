package co.edu.cue.envios;

public enum Zona {
    LOCAL(8_000),
    REGIONAL(15_000),
    NACIONAL(25_000);

    private final int tarifaBase;

    Zona(int tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public int getTarifaBase() {
        return tarifaBase;
    }
}
