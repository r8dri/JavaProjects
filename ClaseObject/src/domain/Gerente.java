package domain;

public class Gerente extends Empleado{
    private double sueldo;
    private String departamento;

    public Gerente(int edad, String nombre, double sueldo, String departamento) {
        super(edad, nombre);
        this.sueldo = sueldo;
        this.departamento = departamento;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Gerente{");
        sb.append("sueldo=").append(sueldo);
        sb.append(", departamento='").append(departamento).append('\'');
        sb.append('}');
        return sb.toString();
    }

}
