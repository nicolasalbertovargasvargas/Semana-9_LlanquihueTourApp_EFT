package app;

import data.GestorTienda;
import model.Cliente;
import model.OrdenDeCompra;
import model.Producto;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal del sistema de gestión de tienda - EFT Semana 9.
 *
 * **Punto de entrada del programa. Demuestra, en orden, cada uno de
 * los requisitos de la pauta: colecciones cargadas desde archivos
 * .txt, búsquedas y filtros, registro de una nueva orden de compra
 * (con sobrecarga de método), manejo de la excepción personalizada
 * RutInvalidoException, y el registro general polimórfico usando
 * instanceof.**
 *
 * @author Nicolás Vargas
 */
public class Main {

    /**
     * Método principal que ejecuta el sistema.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {

        // 1.0 Crear el gestor de la tienda (carga clientes.txt, productos.txt y personal interno)
        GestorTienda gestor = new GestorTienda();

        // 2.0 Mostrar los clientes cargados desde el archivo
        System.out.println("--- CLIENTES CARGADOS DESDE clientes.txt ---");
        for (Cliente c : gestor.getClientes()) {
            c.mostrarDatos();
        }
        System.out.println();

        // 3.0 Mostrar el catálogo de productos cargado desde el archivo
        System.out.println("--- CATALOGO DE PRODUCTOS CARGADO DESDE productos.txt ---");
        for (Producto p : gestor.getCatalogoProductos().values()) {
            // 3.1 Usar la versión sobrecargada de mostrarDatos() con detalle completo
            p.mostrarDatos(true);
        }
        System.out.println();

        // 4.0 Buscar un cliente por RUT
        System.out.println("--- BUSQUEDA DE CLIENTE POR RUT ---");
        Cliente clienteEncontrado = gestor.buscarClientePorRut("12345678-5");
        if (clienteEncontrado != null) {
            System.out.println("Cliente encontrado: " + clienteEncontrado);
        } else {
            System.out.println("Cliente no encontrado.");
        }
        System.out.println();

        // 5.0 Filtrar productos por precio máximo
        System.out.println("--- PRODUCTOS CON PRECIO MENOR O IGUAL A $40.000 ---");
        List<Producto> productosBaratos = gestor.filtrarProductosPorPrecioMaximo(40000);
        for (Producto p : productosBaratos) {
            System.out.println(p);
        }
        System.out.println();

        // 6.0 Registrar una nueva orden de compra usando la version sobrecargada del metodo
        System.out.println("--- REGISTRO DE UNA NUEVA ORDEN DE COMPRA ---");
        List<Producto> carrito = new ArrayList<>();
        carrito.add(gestor.buscarProductoPorCodigo("P002")); // Mouse Inalambrico
        carrito.add(gestor.buscarProductoPorCodigo("P006")); // Mochila Urbana

        OrdenDeCompra nuevaOrden = gestor.registrarOrden(clienteEncontrado, carrito, "15/07/2026");
        nuevaOrden.mostrarDatos();
        System.out.println();

        // 7.0 Mostrar el registro general polimorfico (clientes, personal, productos y ordenes)
        gestor.mostrarRegistroGeneral();

        // 8.0 Demostracion del manejo de la excepcion personalizada RutInvalidoException
        System.out.println("\n--- PRUEBA DE VALIDACION DE RUT INVALIDO ---");
        try {
            new model.Rut("11.111.111-9"); // digito verificador incorrecto a proposito
        } catch (Validar.RutInvalidoException ex) {
            System.out.println("Se capturo la excepcion esperada: " + ex.getMessage());
        }
    }
}
