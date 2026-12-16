package domain;

public abstract class Producto {
    protected String tipoProducto;
    protected String nombreProducto;
    protected double precio;
    private final int idProducto;
    private static int contadorProductos;

    private Producto() {
        this.idProducto = ++Producto.contadorProductos;
    }
    protected Producto(String tipoProducto, double precio, String nombreProducto) {
        this();
        this.tipoProducto = tipoProducto;
        this.precio = precio;
        this.nombreProducto = nombreProducto;
    }

    public abstract double calcularIva(double precio);

    public String getTipoProducto() {
        return tipoProducto;
    }

    public void setTipoProducto(String tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Producto{");
        sb.append("tipoProducto='").append(tipoProducto).append('\'');
        sb.append(", nombreProducto='").append(nombreProducto).append('\'');
        sb.append(", precio=").append(precio);
        sb.append(", idProducto=").append(idProducto);
        sb.append('}');
        return sb.toString();
    }
}
