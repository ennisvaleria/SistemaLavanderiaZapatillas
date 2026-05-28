/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemalavandería.Clases;

/**
 *
 * @author valer
 */
public class DetalleVenta {
    private int idDetalleVenta;
    private int cantidad;
    private double precioUnitario;
    private double subTotal;
    private Venta venta;
    private Producto producto;
    
    public DetalleVenta(int idDetalleVenta, int cantidad,
            Venta venta, Producto producto)
    {
        this.idDetalleVenta = idDetalleVenta;
        this.cantidad = cantidad;
        this.venta = venta;
        this.producto = producto;
        this.precioUnitario = producto.getPrecio();
        this.subTotal = calcularSubTotal();
    }
    
    public double calcularSubTotal()
    {
        return cantidad * precioUnitario;      
    }
    
    public double getSubTotal()
    {
        return this.subTotal;
    }
    
    public String mostrarDatos()
    {
        StringBuilder sb = new StringBuilder();
              sb.append("--- Item ").append(idDetalleVenta).append(" ---\n")
                .append("Cantidad: ").append(cantidad).append("\n")
                .append("Precio Unitario: ").append(precioUnitario).append("\n")
                .append("SubTotal: ").append(subTotal).append("\n")
                .append("Producto: ").append(producto.getNombre()).append("\n")
                .append("Codigo: ").append(producto.getCodigo()).append("\n");

        return sb.toString();
    }
}
