/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemalavandería;

import java.util.Scanner;
import sistemalavandería.Clases.Categoria;
import sistemalavandería.Clases.Cliente;
import sistemalavandería.Clases.ComprobantePago;
import sistemalavandería.Clases.Juridico;
import sistemalavandería.Clases.Natural;
import sistemalavandería.Clases.Producto;
import sistemalavandería.Clases.TipoComprobante;
import sistemalavandería.Clases.Venta;
import sistemalavandería.Gestores.GestorCategoria;
import sistemalavandería.Gestores.GestorCliente;
import sistemalavandería.Gestores.GestorProducto;
import sistemalavandería.Gestores.GestorVenta;

/**
 *
 * @author valer
 */
public class SistemaLavandería {
    
        static Scanner sc = new Scanner(System.in);
        static GestorCliente gc = new GestorCliente();
        static GestorProducto gp = new GestorProducto();
        static GestorVenta gv = new GestorVenta();
        static GestorCategoria gct = new GestorCategoria();
        
    public static void main(String[] args) {
        gct.registrarCategoria("Shampoos");
        gct.registrarCategoria("Espumas");
        gct.registrarCategoria("Complementos");
        
        int opcion;
        do {
        System.out.println("\n=== SISTEMA DE LAVANDERIA DE CALZADO ===");
        System.out.println("1. Gestion de Clientes");
        System.out.println("2. Gestion de Productos");
        System.out.println("3. Gestion de Ventas");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opcion: ");
        opcion = sc.nextInt();
        sc.nextLine();

            switch (opcion) {
                case 1: menuClientes(); 
                    break;
                case 2: menuProductos(); 
                    break;
                case 3: menuVentas(); 
                    break;
                case 4: System.out.println("Saliendo del sistema..."); 
                    break;
                default: System.out.println("Opcion invalida");
                }
        } while (opcion != 4);
        
    }
    
    static void menuClientes(){
        int opcion;
    do {
        System.out.println("\n=== GESTION DE CLIENTES ===");
        System.out.println("1. Registrar Cliente Natural");
        System.out.println("2. Registrar Cliente Juridico");
        System.out.println("3. Buscar Cliente");
        System.out.println("4. Listar Clientes");
        System.out.println("5. Eliminar Cliente");
        System.out.println("6. Volver");
        System.out.print("Seleccione una opcion: ");
        opcion = sc.nextInt();
        sc.nextLine();

        switch (opcion) {
            case 1: registrarNatural(); 
                    break;
            case 2: registrarJuridico(); 
                    break;
            case 3:
                System.out.print("Ingrese DNI o RUC: ");
                String dato = sc.nextLine();
                System.out.println(gc.mostrarCliente(dato));
                break;
            case 4:
                System.out.println(gc.listarClientes());
                break;
            case 5:
                System.out.print("Ingrese DNI o RUC: ");
                String datoEliminar = sc.nextLine();
                gc.eliminarCliente(datoEliminar);
                break;
            case 6: break;
            default: System.out.println("Opcion invalida");
        }
        } while (opcion != 6);
    }
    
    static void registrarNatural()
    {
        System.out.println("\n--- Registrar Cliente Natural ---");
        System.out.print("Ingrese el nombre: "); 
        String nombre = sc.nextLine();
        System.out.print("Ingrese el apellido: "); 
        String apellido = sc.nextLine();
        System.out.print("Ingrese la direccion: "); 
        String direccion = sc.nextLine();
        System.out.print("Ingrese el Correo: "); 
        String correo = sc.nextLine();
        System.out.print("Ingrese el Telefono: "); 
        String telefono = sc.nextLine();
        System.out.print("Ingrese el DNI: "); 
        String dni = sc.nextLine();

        Natural n = new Natural(gc.getContadorId(), nombre, direccion, correo, telefono, dni, apellido);
        
        if (gc.registrarCliente(n)) {
        System.out.println("Cliente registrado correctamente");
        } 
        else 
        {
        System.out.println("Ya existe un cliente con ese DNI");
        }
    }
    
    static void registrarJuridico()
    {
        System.out.println("\n--- Registrar Cliente Juridico ---");
        System.out.print("Ingrese el nombre: "); 
        String nombre = sc.nextLine();
        System.out.print("Ingrese la direccion: "); 
        String direccion = sc.nextLine();
        System.out.print("Ingrese el correo: "); 
        String correo = sc.nextLine();
        System.out.print("Ingrese el Telefono: "); 
        String telefono = sc.nextLine();
        System.out.print("Ingres el RUC: "); 
        String ruc = sc.nextLine();
        System.out.print("Ingrse la Razon Social: "); 
        String razonSocial = sc.nextLine();

        Juridico j = new Juridico(gc.getContadorId(), nombre, direccion, correo, telefono, ruc, razonSocial);
        if (gc.registrarCliente(j)) 
        {
            System.out.println("Cliente registrado correctamente");
        } 
        else 
        {
            System.out.println("Ya existe un cliente con ese RUC");
        }
    }
    
    static void menuProductos()
    {
        int opcion;
    do {
        System.out.println("\n=== GESTION DE PRODUCTOS ===");
        System.out.println("1. Registrar Producto");
        System.out.println("2. Buscar Producto");
        System.out.println("3. Listar Productos");
        System.out.println("4. Listar Productos por Categoria");
        System.out.println("5. Eliminar Producto");
        System.out.println("6. Volver");
        System.out.print("Seleccione una opcion: ");
        opcion = sc.nextInt();
        sc.nextLine();

        switch (opcion) {
            case 1: 
                registrarProducto(); 
                break;
            case 2:
                System.out.print("Ingrese codigo del producto: ");
                String codigo = sc.nextLine();
                Producto p = gp.buscarProducto(codigo);
                if (p != null) System.out.println(p.mostrarDatos());
                break;
            case 3:
                System.out.println(gp.listarProductos());
                break;
            case 4:
                System.out.println(gct.listarCategorias());
                System.out.print("Ingrese ID de categoria: ");
                int idCategoria = sc.nextInt();
                sc.nextLine();
                System.out.println(gp.listarProductosPorCategoria(idCategoria));
                break;
            case 5:
                System.out.print("Ingrese codigo del producto: ");
                String codigoEliminar = sc.nextLine();
                gp.eliminarProducto(codigoEliminar);
                break;
            case 6: break;
            default: System.out.println("Opcion invalida");
            }
        } while (opcion != 6);
    }
    
    static void registrarProducto()
    {
        System.out.println("\n--- Registrar Producto ---");
        System.out.print("Ingrese el codigo: "); 
        String codigo = sc.nextLine();
        System.out.print("Ingrese el nombre: "); 
        String nombre = sc.nextLine();
        System.out.print("Ingrese una descripcion: "); 
        String descripcion = sc.nextLine();
        System.out.print("Ingrese el precio: "); 
        double precio = sc.nextDouble();
        System.out.print("Ingrese el Stock: "); 
        int stock = sc.nextInt();
        sc.nextLine();

        System.out.println("\nCategorias disponibles:");
        System.out.println(gct.listarCategorias());
        System.out.print("Ingrese categoria: "); 
        int idCategoria = sc.nextInt();
        sc.nextLine();
        Categoria categoria = gct.buscarCategoria(idCategoria);

        if (categoria != null) {
            if (gp.registrarProducto(codigo, nombre, descripcion, precio, stock, categoria)) {
                System.out.println("Producto registrado correctamente");
            } 
            else 
            {
            System.out.println("Ya existe un producto con ese codigo");
            }
        } 
        else 
        {
            System.out.println("Categoria no encontrada");
        }
    }
    static void menuVentas()
    {
        int opcion;
        
        do {
        System.out.println("\n=== GESTION DE VENTAS ===");
        System.out.println("1. Registrar Venta");
        System.out.println("2. Listar Ventas");
        System.out.println("3. Buscar Venta");
        System.out.println("4. Eliminar Venta");
        System.out.println("5. Volver");
        System.out.print("Seleccione una opcion: ");
        opcion = sc.nextInt();
        sc.nextLine();

        switch (opcion) {
            case 1: registrarVenta(); break;
            case 2:
                System.out.println(gv.listarVentas());
                break;
            case 3:
                System.out.print("Ingrese ID de venta: ");
                int idVenta = sc.nextInt();
                sc.nextLine();
                Venta v = gv.buscarVenta(idVenta);
                if (v != null) System.out.println(v.mostrarDatos());
                break;
            case 4:
                System.out.print("Ingrese ID de venta: ");
                int idEliminar = sc.nextInt();
                sc.nextLine();
                gv.eliminarVenta(idEliminar);
                break;
            case 5: break;
            default: System.out.println("Opcion invalida");
            }
        } while (opcion != 5);
    }
    
    static void registrarVenta()
    {
        System.out.println("\n--- Registrar Venta ---");
        System.out.print("Ingrese DNI o RUC del cliente: ");
        String dato = sc.nextLine();
        Cliente cliente = gc.obtenerCliente(dato);
        if (cliente == null) {
            System.out.println("Cliente no encontrado");
        return;
        }

        System.out.print("Estado de pago (Pagado/Pendiente): ");
        String estadoPago = sc.nextLine();

        gv.registrarVenta(estadoPago, cliente);
        Venta venta = gv.buscarUltimaVenta();

        String continuar = "s";
            while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\nCategorias disponibles:");
            System.out.println(gct.listarCategorias());
            System.out.print("Ingrese ID de la categoria: ");
            int idcategoria = sc.nextInt();
            sc.nextLine();

            String productosDisponibles = gp.listarProductosPorCategoria(idcategoria);
            if(productosDisponibles.equals("No hay productos disponibles en esta categoria")){
                System.out.println(productosDisponibles);
                continue;
            }
            System.out.println(productosDisponibles);
            System.out.print("Ingrese codigo del producto: ");
            String codigo = sc.nextLine();
            Producto producto = gp.buscarProducto(codigo);

            if (producto != null) {
                if(producto.getCategoria().getIdCategoria() != idcategoria)
                {
                    System.out.println("El producto no pertenece a esta categoria");
                    continue;
                }
                else
                {
                    System.out.println("Ingrese cantidad: ");
                    int cantidad = sc.nextInt();
                    sc.nextLine();
                    if(venta.agregarDetalle(cantidad, producto))
                        System.out.println("Producto agregado correctamente");
                }
            } 
            else 
            {
                System.out.println("Producto no encontrado");
                continue;
            }

            System.out.print("Agregar otro producto? (s/n): ");
            continuar = sc.nextLine();
            }
            
             System.out.println("\nTipos de comprobante:");
             System.out.println("1. Boleta");
            System.out.println("2. Factura");
            System.out.print("Seleccione tipo: ");
            int tipoOpcion = sc.nextInt();
            sc.nextLine();

            TipoComprobante tipo;
            if (tipoOpcion == 1) 
            {
                tipo = new TipoComprobante(1, "Boleta");
            } 
            else 
            {
                tipo = new TipoComprobante(2, "Factura");
            }

        System.out.print("Ingrese descuento (0 si no hay): ");
        double descuento = sc.nextDouble();
        sc.nextLine();

        System.out.print("Ingrese numero de comprobante (ej: B001-00001): ");
        String numeroComprobante = sc.nextLine();

        ComprobantePago comprobante = new ComprobantePago(1, numeroComprobante, 
                                                      descuento, venta, tipo);
        System.out.println(comprobante.generarComprobante());

    }
}
