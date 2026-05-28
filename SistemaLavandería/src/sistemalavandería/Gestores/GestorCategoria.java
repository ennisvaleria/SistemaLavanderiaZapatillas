/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemalavandería.Gestores;

import java.util.ArrayList;
//import java.util.Iterator;
import sistemalavandería.Clases.Categoria;

/**
 *
 * @author valer
 */
public class GestorCategoria {
    private ArrayList<Categoria> listaCategorias;
    private int contadorId;
    
    public GestorCategoria()
    {
        listaCategorias = new ArrayList<>();
        contadorId= 1;
    }
    //antes era boolean
    public void registrarCategoria(String nombre)
    {
        //if(!duplicadoCategoria(nombre))
        //{
            Categoria c = new Categoria(contadorId, nombre);
            listaCategorias.add(c);
            contadorId++;
            //return true;
        //}
        //return false;
    }
    
    //public boolean duplicadoCategoria(String nombre)
    //{
    //    for(Categoria c: listaCategorias)
    //    {
    //        if(c.getNombre().equalsIgnoreCase(nombre))
    //        {
    //            return true;
    //        }
    //    }
    //    return false;
    //}
    
    public Categoria buscarCategoria(int idCategoria)
    {
        for(Categoria c: listaCategorias)
        {
            if(c.getIdCategoria()== idCategoria )
            {
                return c;
            }
        }
        System.out.println("Categoria no encontrada");
        return null;
    }
    public String listarCategorias()
    {
        StringBuilder sb = new StringBuilder();
        if(listaCategorias.isEmpty())
        {
            sb.append("No hay categorias registradas");
            
        }
        else
        {
            for(Categoria c: listaCategorias)
            {
                sb.append(c.mostrarDatos()).append("\n")
                  .append("-------------------")
                        .append("\n");
            }
        }
        return sb.toString();
    }
    /*public void eliminarCategoria(String nombre)
    {
        Iterator<Categoria> iterator = listaCategorias.iterator();
        while(iterator.hasNext())
        {
            Categoria c = iterator.next();
            if(c.getNombre().equalsIgnoreCase(nombre))
            {
                iterator.remove();
                System.out.println("Categoria elimiada");
                return;
            }
        }
        System.out.println("Categoria no encontrada");
    }
    */
}
