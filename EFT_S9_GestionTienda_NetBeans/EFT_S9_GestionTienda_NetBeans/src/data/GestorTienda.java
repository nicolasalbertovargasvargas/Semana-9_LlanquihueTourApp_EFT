package data;

import interfaces.Registrable;
import model.Cliente;
import model.Direccion;
import model.Empleado;
import model.OrdenDeCompra;
import model.Producto;
import model.Proveedor;
import model.Rut;
import utils.LectorArchivos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

/**
 * Clase encargada de gestionar las colecciones principales del
 * sistema: clientes, catálogo de productos, historial de órdenes de
 * compra, y el personal interno (empleados y proveedores).
 *
 * **Utiliza tres tipos de colecciones distintas, tal como lo pide la
 * pauta: ArrayList para los clientes, HashMap (LinkedHashMap) para el
 * catálogo de productos indexado por código, y Stack para el
 * historial de órdenes de compra (la más reciente queda arriba de
 * la pila).**
 *
 * @author Nicolás Vargas
 */
public class GestorTienda {

    // 1.0 Colecciones principales del sistema
    /** 1.1 Lista de clientes registrados (ArrayList) */
    private List<Cliente> clientes;

    /** 1.2 Catálogo de productos registrados por código (HashMap) */
    private Map<String, Producto> catalogoProductos;

    /** 1.3 Historial de órdenes de compra, la más reciente arriba (Stack) */
    private Stack<OrdenDeCompra> historialOrdenes;

    /** 1.4 Personal interno de la tienda: empleados y proveedores */
    private List<Registrable> personal;

    /** 1.5 Contador para asignar números de orden correlativos */
    private int contadorOrdenes;

    // =========================================================
    // 2.0 Constructor
    // =========================================================

    /**
     * 2.1 Constructor de GestorTienda.
     * Inicializa las colecciones y carga los datos de prueba desde
     * los archivos .txt y desde código (personal interno).
     */
    public GestorTienda() {
        // 2.1.1 Inicializar las colecciones vacías
        this.clientes = new ArrayList<>();
        this.catalogoProductos = new LinkedHashMap<>();
        this.historialOrdenes = new Stack<>();
        this.personal = new ArrayList<>();
        this.contadorOrdenes = 1;

        // 2.1.2 Cargar los datos de prueba
        cargarDatosDesdeArchivos();
        cargarPersonalInterno();
    }

    // =========================================================
    // 3.0 Carga de datos desde archivos .txt
    // =========================================================

    /**
     * 3.1 Carga los clientes y productos desde los archivos .txt
     * ubicados en la carpeta recursos/, utilizando la clase
     * utilitaria LectorArchivos.
     */
    private void cargarDatosDesdeArchivos() {
        try {
            // 3.1.1 Leer clientes desde clientes.txt
            clientes.addAll(LectorArchivos.leerClientes("recursos/clientes.txt"));

            // 3.1.2 Leer productos desde productos.txt
            catalogoProductos.putAll(LectorArchivos.leerProductos("recursos/productos.txt"));

        } catch (IOException ex) {
            System.out.println("No se pudieron cargar los archivos de datos: " + ex.getMessage());
        }
    }

    /**
     * 3.2 Carga un empleado y un proveedor de prueba directamente
     * desde código (no forman parte de los archivos .txt).
     */
    private void cargarPersonalInterno() {
        try {
            // 3.2.1 Crear un empleado de prueba
            Empleado empleado = new Empleado(
                    "Rodrigo Fernandez",
                    new Rut("76543210-3"),
                    new Direccion("Av. Costanera", 55, "Puerto Montt", "Los Lagos"),
                    "Vendedor",
                    650000
            );
            personal.add(empleado);

            // 3.2.2 Crear un proveedor de prueba
            Proveedor proveedor = new Proveedor(
                    "Distribuidora Sur Ltda.",
                    new Rut("55555555-5"),
                    new Direccion("Ruta 5 Sur", 900, "Puerto Varas", "Los Lagos"),
                    "Distribuidora Sur Ltda.",
                    "Distribucion Tecnologica"
            );
            personal.add(proveedor);

        } catch (Validar.RutInvalidoException ex) {
            // 3.2.3 Si algún RUT de prueba fuera inválido, se informa por consola
            System.out.println("Error al cargar el personal interno: " + ex.getMessage());
        }
    }

    // =========================================================
    // 4.0 Registro de clientes
    // =========================================================

    /**
     * 4.1 Agrega un nuevo cliente ya construido a la colección.
     *
     * @param cliente Cliente a agregar
     */
    public void agregarCliente(Cliente cliente) {
        // 4.1.1 Agregar el cliente a la lista y registrarlo
        clientes.add(cliente);
        cliente.registrar();
    }

    /**
     * 4.2 Busca un cliente por su RUT.
     *
     * @param rutBuscado RUT en formato "12345678-5"
     * @return Cliente encontrado, o null si no existe
     */
    public Cliente buscarClientePorRut(String rutBuscado) {
        // 4.2.1 Recorrer la lista de clientes comparando el RUT como texto
        for (Cliente c : clientes) {
            if (c.getRut().toString().equalsIgnoreCase(rutBuscado)) {
                return c;
            }
        }
        return null;
    }

    // =========================================================
    // 5.0 Consulta del catálogo de productos
    // =========================================================

    /**
     * 5.1 Busca un producto por su código dentro del catálogo (HashMap).
     *
     * @param codigo Código del producto
     * @return Producto encontrado, o null si no existe
     */
    public Producto buscarProductoPorCodigo(String codigo) {
        return catalogoProductos.get(codigo);
    }

    /**
     * 5.2 Filtra los productos del catálogo cuyo precio no supere el
     * máximo indicado.
     *
     * @param precioMaximo Precio máximo a filtrar
     * @return Lista de productos que cumplen la condición
     */
    public List<Producto> filtrarProductosPorPrecioMaximo(double precioMaximo) {
        List<Producto> resultado = new ArrayList<>();
        // 5.2.1 Recorrer el catálogo y filtrar por precio
        for (Producto p : catalogoProductos.values()) {
            if (p.getPrecio() <= precioMaximo) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    // =========================================================
    // 6.0 Registro de órdenes de compra (con sobrecarga de método)
    // =========================================================

    /**
     * 6.1 Registra una orden de compra ya construida en el historial (Stack).
     *
     * @param orden Orden de compra a registrar
     */
    public void registrarOrden(OrdenDeCompra orden) {
        // 6.1.1 Apilar la orden (queda como la más reciente)
        historialOrdenes.push(orden);
        orden.registrar();
    }

    /**
     * 6.2 Sobrecarga de registrarOrden(): construye la orden a partir
     * de un cliente y una lista de productos, descontando el stock
     * correspondiente, y luego la registra en el historial.
     *
     * **Esta es la sobrecarga de método solicitada en la pauta: mismo
     * nombre (registrarOrden), distinta cantidad y tipo de
     * parámetros.**
     *
     * @param cliente   Cliente que realiza la compra
     * @param productos Lista de productos a comprar
     * @param fecha     Fecha de la orden
     * @return La orden de compra creada y registrada
     */
    public OrdenDeCompra registrarOrden(Cliente cliente, List<Producto> productos, String fecha) {
        // 6.2.1 Descontar stock de cada producto incluido
        for (Producto p : productos) {
            p.descontarStock(1);
        }

        // 6.2.2 Construir la nueva orden con número correlativo
        OrdenDeCompra nuevaOrden = new OrdenDeCompra(contadorOrdenes, cliente, productos, fecha);
        contadorOrdenes++;

        // 6.2.3 Registrarla usando la otra versión del método (reutilización)
        registrarOrden(nuevaOrden);

        return nuevaOrden;
    }

    /**
     * 6.3 Retorna y remueve la orden más reciente del historial (Stack.pop()).
     *
     * @return La última orden registrada, o null si el historial está vacío
     */
    public OrdenDeCompra obtenerUltimaOrden() {
        // 6.3.1 Validar que el historial no esté vacío antes de sacar el tope
        if (historialOrdenes.isEmpty()) {
            return null;
        }
        return historialOrdenes.pop();
    }

    // =========================================================
    // 7.0 Registro general polimórfico (con instanceof)
    // =========================================================

    /**
     * 7.1 Muestra por consola el registro general de todas las
     * entidades del sistema que implementan Registrable: clientes,
     * empleados, proveedores, productos y órdenes de compra.
     *
     * **Se construye una lista genérica List<Registrable> que agrupa
     * objetos de jerarquías completamente distintas. Al recorrerla se
     * usa instanceof para identificar el tipo real de cada objeto y
     * anteponer una etiqueta específica.**
     */
    public void mostrarRegistroGeneral() {

        // 7.1.1 Construir la lista polimórfica combinando todas las fuentes
        List<Registrable> todos = new ArrayList<>();
        todos.addAll(clientes);
        todos.addAll(personal);
        todos.addAll(catalogoProductos.values());
        todos.addAll(historialOrdenes);

        System.out.println("==================================================");
        System.out.println("   REGISTRO GENERAL - SISTEMA DE GESTION TIENDA   ");
        System.out.println("==================================================\n");

        // 7.1.2 Recorrer la colección con for-each
        for (Registrable entidad : todos) {

            // 7.1.3 Invocar el método polimórfico común mostrarDatos()
            entidad.mostrarDatos();

            // 7.1.4 Usar instanceof para diferenciar el tipo real del objeto
            if (entidad instanceof Cliente) {
                System.out.println("   -> Tipo: Cliente\n");
            } else if (entidad instanceof Empleado) {
                System.out.println("   -> Tipo: Empleado\n");
            } else if (entidad instanceof Proveedor) {
                System.out.println("   -> Tipo: Proveedor\n");
            } else if (entidad instanceof Producto) {
                System.out.println("   -> Tipo: Producto\n");
            } else if (entidad instanceof OrdenDeCompra) {
                System.out.println("   -> Tipo: Orden de Compra\n");
            }
        }

        System.out.println("==================================================");
        System.out.println("   FIN DEL REGISTRO                              ");
        System.out.println("==================================================");
    }

    // =========================================================
    // 8.0 Getters de las colecciones
    // =========================================================

    /** 8.1 Retorna la lista de clientes. @return Lista de clientes */
    public List<Cliente> getClientes() {
        return clientes;
    }

    /** 8.2 Retorna el catálogo de productos. @return Mapa de productos */
    public Map<String, Producto> getCatalogoProductos() {
        return catalogoProductos;
    }

    /** 8.3 Retorna el historial de órdenes. @return Pila de órdenes */
    public Stack<OrdenDeCompra> getHistorialOrdenes() {
        return historialOrdenes;
    }
}
