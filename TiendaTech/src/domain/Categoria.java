package domain;

public enum Categoria {
    PRODUCTO_FISICO("Producto Fisico") {
        @Override
        public double tasaIva() {
            return 0.16;
        }
    },
    PRODUCTO_DIGITAL("Producto Digital") {
        @Override
        public double tasaIva() {
            return 0.25;
        }
    },
    SERVICIO("Servicio") {
        @Override
        public double tasaIva() {
            return 0.0;
        }
    };
    private final String tipoProducto;

    Categoria(String tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    public String getTipoProducto() {
        return tipoProducto;
    }

    public abstract double tasaIva();

}
