package mx.com.r8.bibloteca.domain;

public enum Categoria {
    CIENCIA(45),
    LITERATURA(60),
    HISTORIA(30),
    ARTE(15),
    MANUALES(15);

    private final int maxDiasPrestamo;

    Categoria(int maxDiasPrestamo) {
        this.maxDiasPrestamo = maxDiasPrestamo;
    }

    public int getMaxDiasPrestamo() {
        return maxDiasPrestamo;
    }
}
