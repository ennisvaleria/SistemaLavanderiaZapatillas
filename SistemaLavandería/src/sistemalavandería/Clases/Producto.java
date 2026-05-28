/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemalavandería.Clases;

import java.time.LocalDate;

/**
 *
 * @author valer
 */
public class Producto {
    private int idProducto;
    private String codigo;
    private int stock;
    private String nombre;
    private String descripcion;
    private LocalDate fechaIngreso;
    private double precio;
    private Categoria categoria;
    
    public Producto(int idProducto, String codigo, int stock, String nombre,
            String descripcion, double precio, Categoria categoria)
    {
        this.idProducto = idProducto;
        this.codigo = codigo;
        this.stock = stock;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaIngreso = LocalDate.now();
        this.precio = precio;
        this.categoria = categoria;
    }
    
    public String getCodigo()
    {
        return this.codigo;
    }
    
    public String getNombre()
    {
        return this.nombre;
    }
    
    public double getPrecio()
    {
        return this.precio;
    }
    
    public int getStock()
    {
        return this.stock;
    }
    
    public Categoria getCategoria()
    {
        return this.categoria;
    }
    
    public boolean reducirStock(int cantidad)
    {
        if(cantidad > this.stock)
        {
            System.out.println("Stock insuficiente :( ");
            return false;
        } 
        else 
        {
            this.stock -= cantidad;
            return true;
        }
    }
    
    /*public void aumentarStock(int cantidad)
    {
        if(cantidad<=0)
        {
            System.out.println("La cantidad debe ser mayor a 0 ");
            
        }
        else
        {
            this.stock += cantidad;
        }
    }
    */
    public String mostrarDatos()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Producto ---\n")
                .append("Codigo: ").append(codigo).append("\n")
                        .append("Nombre: ").append(nombre).append("\n")
                .append("Descripcion: ").append(descripcion).append("\n")
                .append("Stock: ").append(stock).append("\n")
                .append("Precio: ").append(precio).append("\n")
                .append("Fecha Ingreso: ").append(fechaIngreso).append("\n")
                .append(categoria.mostrarDatos());
        return sb.toString();
    }
}
