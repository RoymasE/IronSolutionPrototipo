package Modelo;

public class Empleado {

    private static int contadorId = 1; 
    private int id;
    private String dni;
    private String nombre;
    private String telefono;
    private String correo;
    private String area;
    private String cargo;
    private String turno;
    private double sueldo;
    private String fechaIngreso;

    public Empleado(String dni, String nombre, String telefono, String correo,
            String area, String cargo, String turno, double sueldo, String fechaIngreso) {
        this.id = contadorId++;
        this.dni = dni;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.area = area;
        this.cargo = cargo;
        this.turno = turno;
        this.sueldo = sueldo;
        this.fechaIngreso = fechaIngreso;
    }

    // -------------------- Getters y Setters --------------------
    public int getId() {
        return id;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }
}
