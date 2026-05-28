/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemalavandería.Clases;

/**
 *
 * @author valer
 */
public class Categoria {
    private int idCategoria;
    private String nombre;
    
    public Categoria(int idCategoria, String nombre)
    {
        this.idCategoria = idCategoria;
        this.nombre = nombre;
    }
    
    public int getIdCategoria()
    {
        return this.idCategoria;
    }
    
    public String getNombre()
    {
        return this.nombre;
    }
    
    public String mostrarDatos()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Categoria ---\n")
                .append("ID: ").append(idCategoria).append("\n")
                .append("Nombre: ").append(nombre).append("\n");
        return sb.toString();
    }
    
    
}
