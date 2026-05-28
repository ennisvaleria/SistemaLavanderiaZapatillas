/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemalavandería.Gestores;

import java.util.ArrayList;
import java.util.Iterator;
import sistemalavandería.Clases.Cliente;
import sistemalavandería.Clases.Venta;

/**
 *
 * @author valer
 */
public class GestorVenta {
    private ArrayList<Venta> ventas;
    private int contadorId;
    
    public GestorVenta()
    {
        ventas = new ArrayList<>();
        contadorId = 1;
    }
    
    public void registrarVenta(String estadoPago, Cliente cliente)
    {
        Venta venta = new Venta(contadorId, estadoPago, cliente);
        ventas.add(venta);
        contadorId++;
        System.out.println("Venta registrada correctamente");
    }
    
    public String listarVentas()
    {
        StringBuilder sb = new StringBuilder();
        if(ventas.isEmpty())
        {
            sb.append("No hay ventas registradas");
        }
        else
        {
            for(Venta v: ventas)
            {
                sb.append(v.mostrarDatos()).append("\n")
                  .append("--------------------")
                  .append("\n");
            }
        }
        return sb.toString();
    }
    
    public Venta buscarVenta(int idVenta)
    {
        for (Venta v: ventas)
        {
            if(v.getIdVenta() == idVenta)
            {
                return v;
            }
        }
        System.out.println("Venta no encontrada");
        return null;
    }
    
    public void eliminarVenta(int idVenta)
    {
        Iterator<Venta> iterator = ventas.iterator();
        while(iterator.hasNext())
        {
            Venta v = iterator.next();
            if(v.getIdVenta() == idVenta)
            {
                iterator.remove();
                System.out.println("Venta eliminada correctamente");
                return;
            }
        }
        System.out.println("Venta no encontrada");
    }
    
    public Venta buscarUltimaVenta()
    {
        if(!ventas.isEmpty())
        {
            return ventas.get(ventas.size()-1);
        }
        return null;
    }
    
}
