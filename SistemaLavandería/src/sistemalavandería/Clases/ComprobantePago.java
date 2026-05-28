/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemalavandería.Clases;

import java.time.LocalDateTime;
import sistemalavandería.Interfaces.Facturable;

/**
 *
 * @author valer
 */
public class ComprobantePago implements Facturable{
    private int idComprobantePago;
    private String numeroComprobante;
    private double subTotal;
    private double costoTotal;
    private double descuento;
    private LocalDateTime fechaEmision;
    private Venta venta;
    private TipoComprobante tipoComprobante;
    
    
    public ComprobantePago(int idComprobantePago, String numeroComprobante,
            double descuento, Venta venta, TipoComprobante tipoComprobante)
    {
        this.idComprobantePago = idComprobantePago;
        this.numeroComprobante = numeroComprobante;
        this.descuento = descuento;
        this.fechaEmision = LocalDateTime.now();
        this.venta = venta;
        this.tipoComprobante = tipoComprobante;
        this.subTotal = calcularSubTotal();
        this.costoTotal = calcularTotal(); 
    }
    
    public double calcularSubTotal()
    {
        return venta.getSubTotal();
    }
    
    @Override
    public double calcularTotal()
    {
        return subTotal - descuento;
    }
    
    @Override
    public String generarComprobante()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("=============================\n")
          .append("     COMPROBANTE DE PAGO     \n")
          .append("=============================\n")
                .append("Numero: ").append(numeroComprobante).append("\n")
                .append("Fecha: ").append(fechaEmision).append("\n")
                .append("Tipo: ").append(tipoComprobante.getNombre()).append("\n")
          .append("-----------------------------\n")
                .append(venta.mostrarDatos())
          .append("-----------------------------\n")
                .append("Descuento: ").append(descuento).append("\n")
                .append("SubTotal: ").append(subTotal).append("\n")
                .append("TOTAL: ").append(costoTotal).append("\n")
          .append("=============================\n");
        return sb.toString();
    }
    public String mostrarDatos()
    {
        return generarComprobante();
    }
}
