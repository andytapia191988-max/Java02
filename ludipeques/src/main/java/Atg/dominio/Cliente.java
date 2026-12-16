package Atg.dominio;

public class Cliente {

    // Atributos
    private int idCliente;
    private String cedula;
    private String nombre;
    private String telefono;
    private String email;
    private String direccion;

    // Constructor
    public Cliente(
        int idCliente,
        String cedula,
        String nombre,
        String telefono,
        String email,
        String direccion)
    {
        this.idCliente = idCliente;
        this.cedula = cedula;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
    }

    // Metodos getters
    public int getIdCliente() {
        return idCliente;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public String getDireccion() {
        return direccion;
    }
}