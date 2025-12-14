package Modelo;

public class Producto {

    private int id;
    private String codigo;
    private String nombre;
    private int stock;
    private double precio;
    private String proveedor;

    public Producto(int id, String codigo, String nombre, int stock, double precio, String proveedor) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = stock;
        this.precio = precio;
        this.proveedor = proveedor;
    }  

    public Producto(int id, String codigo, String nombre, int stock, double precio) {
        this(id, codigo, nombre, stock, precio, "Desconocido");
    } 

    public int getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public double getPrecio() {
        return precio;
    }

    public String getProveedor() {
        return proveedor;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }
}
