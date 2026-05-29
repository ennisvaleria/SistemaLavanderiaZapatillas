/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemalavandería.Clases;

import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 *
 * @author valer
 */
public class Venta {
    private int idVenta;
    private LocalDateTime fechaVenta;
    private double subTotal;
    private String estadoPago;
    private Cliente cliente;
    private ArrayList<DetalleVenta> detalles;
    private int contadorItem;
    
    public Venta(int idVenta, String estadoPago, Cliente cliente)
    {
        this.idVenta = idVenta;
        this.estadoPago = estadoPago;
        this.cliente = cliente;
        this.fechaVenta = LocalDateTime.now();
        this.detalles = new ArrayList<>();
        this.subTotal = 0;
        this.contadorItem = 1;
    }
    
    public boolean agregarDetalle(int cantidad, Producto producto)
    {
        if(producto.reducirStock(cantidad))
        {
            DetalleVenta detalle = new DetalleVenta(contadorItem, cantidad, this, producto);
            detalles.add(detalle);
            this.subTotal += detalle.getSubTotal();
            contadorItem++;
            return true;
        }
        return false;
    }
    
    public double getSubTotal()
    {
        return this.subTotal;
    }
    
    public int getIdVenta()
    {
        return this.idVenta;
    }
    
    public Cliente getCliente() 
    {
        return this.cliente;
    }
    
    public String mostrarDatos()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Datos de venta ---\n")
                .append("ID Venta: ").append(idVenta).append("\n")
                .append("Fecha: ").append(fechaVenta).append("\n")
                .append("Estado pago: ").append(estadoPago).append("\n")
                .append(cliente.mostrarDatos())
                .append("--- Detalle Venta ---\n");
        for(DetalleVenta d: detalles)
        {
            sb.append(d.mostrarDatos());
        }
        return sb.toString();
    }
}
