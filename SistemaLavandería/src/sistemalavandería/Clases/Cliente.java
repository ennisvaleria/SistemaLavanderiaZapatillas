/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemalavandería.Clases;

/**
 *
 * @author valer
 */
public abstract class Cliente {
    private int idCliente;
    private String nombre;
    private String direccion;
    private String correo;
    private String telefono;
    
    public Cliente(int idCliente, String nombre, String direccion, String correo, String telefono)
    {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.direccion = direccion;
        this.correo = correo;
        this.telefono = telefono;
    }
    
    public int getIdCliente()
    {
        return this.idCliente;
    }
    
    public String mostrarDatos()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Datos del Cliente ---\n")
                .append("ID: ").append(idCliente).append("\n")
                .append("Nombre: ").append(nombre).append("\n")
                .append("Direccion: ").append(direccion).append("\n")
                .append("Correo: ").append(correo).append("\n")
                .append("Telefono: ").append(telefono).append("\n");
        return sb.toString();
    }
}
