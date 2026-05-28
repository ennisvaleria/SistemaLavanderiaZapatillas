/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemalavandería.Gestores;

import java.util.ArrayList;
import java.util.Iterator;
import sistemalavandería.Clases.Categoria;
import sistemalavandería.Clases.Producto;

/**
 *
 * @author valer
 */
public class GestorProducto {
    private ArrayList<Producto> listaProductos;
    private int contadorId;

    public GestorProducto() {
        listaProductos = new ArrayList<>();
        contadorId = 1;
    }

    public boolean registrarProducto(String codigo, String nombre, String descripcion,
                                     double precio, int stock, Categoria categoria) {
        if (!duplicadoProducto(codigo)) {
            Producto p = new Producto(contadorId, codigo, stock, nombre, 
                                      descripcion, precio, categoria);
            listaProductos.add(p);
            contadorId++;
            return true;
        }
        return false;
    }

    public boolean duplicadoProducto(String codigo) {
        for (Producto p : listaProductos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return true;
            }
        }
        return false;
    }

    public Producto buscarProducto(String codigo) {
        for (Producto p : listaProductos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    public String listarProductos() {
        StringBuilder sb = new StringBuilder();
        if (listaProductos.isEmpty()) {
            sb.append("No hay productos registrados");
        } else {
            for (Producto p : listaProductos) {
                sb.append(p.mostrarDatos()).append("\n")
                  .append("--------------------")
                  .append("\n");
            }
        }
        return sb.toString();
    }

    public String listarProductosPorCategoria(int idCategoria) {
        StringBuilder sb = new StringBuilder();
        boolean hayProductos = false;
        for (Producto p : listaProductos) {
            if (p.getCategoria().getIdCategoria() == idCategoria
                && p.getStock() > 0) {
                sb.append(p.mostrarDatos()).append("\n")
                  .append("--------------------")
                  .append("\n");
                hayProductos = true;
            }
        }
        if (!hayProductos) {
            sb.append("No hay productos disponibles en esta categoria");
        }
        return sb.toString();
    }

    public void eliminarProducto(String codigo) {
        Iterator<Producto> iterator = listaProductos.iterator();
        while (iterator.hasNext()) {
            Producto p = iterator.next();
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                iterator.remove();
                System.out.println("Producto eliminado correctamente");
                return;
            }
        }
        System.out.println("Producto no encontrado");
    }
}
