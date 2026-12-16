package domain;

import domain.Categoria;

public class ProductoFisico extends Producto{


    public ProductoFisico(String tipoProducto, double precio, String nombreProducto) {
        super(tipoProducto, precio, nombreProducto);
    }

    @Override
    public double calcularIva(double precio) {
        return precio * Categoria.PRODUCTO_FISICO.tasaIva();
    }

}
