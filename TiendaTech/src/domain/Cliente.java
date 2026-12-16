package domain;

public class Cliente extends Persona{
    private final int idCliente;
    private static int contadorClientes;

    public Cliente(String nombre, int edad, String domicilio) {
        super(nombre, edad, domicilio);
        this.idCliente = ++Cliente.contadorClientes;
    }

    public int getIdCliente() {
        return idCliente;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Cliente{");
        sb.append("idCliente=").append(idCliente);
        sb.append('}');
        sb.append(super.toString());
        return sb.toString();
    }
}
