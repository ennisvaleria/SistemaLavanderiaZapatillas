/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemalavandería.Gestores;

import java.util.ArrayList;
import java.util.Iterator;
import sistemalavandería.Clases.Cliente;
import sistemalavandería.Clases.Juridico;
import sistemalavandería.Clases.Natural;

/**
 *
 * @author valer
 */
public class GestorCliente {
    private ArrayList<Cliente> listaClientes;
    private int contadorId;

    public GestorCliente() {
        listaClientes = new ArrayList<>();
        contadorId = 1;
    }

    public boolean registrarCliente(Cliente c) {
        if (c instanceof Natural) {
            Natural n = (Natural) c;
            if (!duplicadoDNI(n.getDNI())) {
                listaClientes.add(c);
                contadorId++;
                return true;
            }
        } else if (c instanceof Juridico) {
            Juridico j = (Juridico) c;
            if (!duplicadoRUC(j.getRUC())) {
                listaClientes.add(c);
                contadorId++;
                return true;
            }
        }
        return false;
    }
    public int getContadorId()
    {
        return this.contadorId;
    }

    public boolean duplicadoDNI(String dni) {
        for (Cliente c : listaClientes) {
            if (c instanceof Natural) {
                Natural n = (Natural) c;
                if (n.getDNI().equalsIgnoreCase(dni)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean duplicadoRUC(String ruc) {
        for (Cliente c : listaClientes) {
            if (c instanceof Juridico) {
                Juridico j = (Juridico) c;
                if (j.getRUC().equalsIgnoreCase(ruc)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String mostrarCliente(String dato) {
        StringBuilder sb = new StringBuilder();
        Cliente encontrado = null;

        for (Cliente c : listaClientes) {
            if (c instanceof Natural) {
                Natural n = (Natural) c;
                if (n.getDNI().equalsIgnoreCase(dato)) {
                    encontrado = n;
                    break;
                }
            } else if (c instanceof Juridico) {
                Juridico j = (Juridico) c;
                if (j.getRUC().equalsIgnoreCase(dato)) {
                    encontrado = j;
                    break;
                }
            }
        }

        if (encontrado != null) {
            sb.append(encontrado.mostrarDatos());
        } else {
            sb.append("Cliente no encontrado");
        }
        return sb.toString();
    }

    public String listarClientes() {
        StringBuilder sb = new StringBuilder();
        if (listaClientes.isEmpty()) {
            sb.append("No hay clientes registrados");
        } else {
            for (Cliente c : listaClientes) {
                sb.append(c.mostrarDatos()).append("\n")
                  .append("--------------------")
                  .append("\n");
            }
        }
        return sb.toString();
    }

    public void eliminarCliente(String dato) {
        Iterator<Cliente> iterator = listaClientes.iterator();
        while (iterator.hasNext()) {
            Cliente c = iterator.next();
            if (c instanceof Natural) {
                Natural n = (Natural) c;
                if (n.getDNI().equalsIgnoreCase(dato)) {
                    iterator.remove();
                    System.out.println("Cliente eliminado correctamente");
                    return;
                }
            } else if (c instanceof Juridico) {
                Juridico j = (Juridico) c;
                if (j.getRUC().equalsIgnoreCase(dato)) {
                    iterator.remove();
                    System.out.println("Cliente eliminado correctamente");
                    return;
                }
            }
        }
        System.out.println("Cliente no encontrado");
    }

    public Cliente obtenerCliente(String dato) {
        for (Cliente c : listaClientes) {
            if (c instanceof Natural) {
                Natural n = (Natural) c;
                if (n.getDNI().equalsIgnoreCase(dato)) {
                    return n;
                }
            } else if (c instanceof Juridico) {
                Juridico j = (Juridico) c;
                if (j.getRUC().equalsIgnoreCase(dato)) {
                    return j;
                }
            }
        }
        return null;
    }
}
