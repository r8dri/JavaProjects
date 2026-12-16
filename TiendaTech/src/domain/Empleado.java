package domain;

public class Empleado extends Persona{
    private final int idEmpleado;
    private static int contadorEmpleados;
    private String area;

    public Empleado(String nombre, int edad, String domicilio, String area) {
        super(nombre, edad, domicilio);
        this.idEmpleado = ++Empleado.contadorEmpleados;
        this.area = area;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Empleado{");
        sb.append("idEmpleado=").append(idEmpleado);
        sb.append(", area='").append(area).append('\'');
        sb.append('}');
        sb.append(super.toString());
        return sb.toString();
    }
}
