package domain;

public class Escritor extends Empleado {

    final TipoEscritura tipoEscritura;

    public Escritor(String nombre, int edad, String ciudad, TipoEscritura tipoEscritura) {
        super(nombre, edad, ciudad);
        this.tipoEscritura = tipoEscritura;
    }

    @Override
    public String traerInfo() {
        return super.traerInfo() + ", tipoEscritura: " + tipoEscritura.getDescripcion();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Escritor{");
        sb.append("tipoEscritura=").append(tipoEscritura);
        sb.append('}');
        sb.append(", ").append(super.toString());
        return sb.toString();
    }

    public TipoEscritura getTipoEscritura() {
        return this.tipoEscritura;
    }
}
