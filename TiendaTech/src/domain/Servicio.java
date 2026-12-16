package domain;

import domain.Categoria;

public class Servicio extends Producto {
    public Servicio(String tipoProducto, double precio, String nombreProducto) {
        super(tipoProducto, precio, nombreProducto);
    }

    @Override
    public double calcularIva(double precio) {
        return precio * Categoria.SERVICIO.tasaIva();
    }
}
