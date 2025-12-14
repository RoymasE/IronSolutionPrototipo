package Modelo;

import java.util.Date;

public class AtencionAlCliente {

    private int id;
    private Cliente cliente; 
    private String tipo;
    private String medio;
    private String estado;
    private String descripcion;
    private Date fecha;

    public AtencionAlCliente(int id, Cliente cliente, String tipo, String medio, String estado, String descripcion, Date fecha) {
        this.id = id;
        this.cliente = cliente;
        this.tipo = tipo;
        this.medio = medio;
        this.estado = estado;
        this.descripcion = descripcion;
        this.fecha = fecha;
    }

    // 🔹 Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMedio() {
        return medio;
    }

    public void setMedio(String medio) {
        this.medio = medio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
}
