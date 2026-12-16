package domain;

import domain.Categoria;

public class ProductoDigital extends Producto {
    public ProductoDigital(String tipoProducto, double precio, String nombreProducto) {
        super(tipoProducto, precio, nombreProducto);
    }

    @Override
    public double calcularIva(double precio) {
        return precio * Categoria.PRODUCTO_DIGITAL.tasaIva();
    }
}
