package mx.com.r8.bibloteca.domain;

import java.time.LocalDate;

public class Socio {
    private final int id;
    private static int contadorSocios;
    private String nombre;
    private String email;
    private LocalDate fechaRegistro;

    public Socio() {
        this.id = ++Socio.contadorSocios;
    }

    public Socio(String nombre, String email, LocalDate fechaRegistro) {
        this();
        this.nombre = nombre;
        this.email = email;
        this.fechaRegistro = fechaRegistro;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Socio{");
        sb.append("id=").append(id);
        sb.append(", nombre='").append(nombre).append('\'');
        sb.append(", email='").append(email).append('\'');
        sb.append(", fechaRegistro=").append(fechaRegistro);
        sb.append('}');
        return sb.toString();
    }
}
