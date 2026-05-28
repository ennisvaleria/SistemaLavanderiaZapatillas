/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemalavandería.Clases;

/**
 *
 * @author valer
 */
public class TipoComprobante {
    
    private int idTipoComprobante;
    private String nombre;
    
    public TipoComprobante(int idTipoComprobante, String nombre)
    {
        this.idTipoComprobante = idTipoComprobante;
        this.nombre = nombre;
    }
    
    public String getNombre()
    {
        return this.nombre;
    }
    
    public String mostrarDatos()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Tipo Comprobante ---\n")
                .append("ID: ").append(idTipoComprobante).append("\n")
                .append("Nombre: ").append(nombre).append("\n");
        return sb.toString();
    }
}
