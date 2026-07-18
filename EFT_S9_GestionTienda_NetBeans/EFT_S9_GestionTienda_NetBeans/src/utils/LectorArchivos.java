package utils;

import Validar.RutInvalidoException;
import model.Cliente;
import model.Direccion;
import model.Producto;
import model.Rut;
import model.Tarjeta;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Clase utilitaria encargada de leer los archivos .txt con datos de
 * prueba y convertir cada línea en el objeto de dominio
 * correspondiente.
 *
 * **Centraliza toda la lógica de lectura de archivos, separando esa
 * responsabilidad de las clases de modelo y de gestión de datos
 * (principio de responsabilidad única).**
 *
 * @author Nicolás Vargas
 */
public class LectorArchivos {

    // 1.0 Separador utilizado en los archivos .txt
    private static final String SEPARADOR = ";";

    // =========================================================
    // 2.0 Lectura de clientes.txt
    // =========================================================

    /**
     * 2.1 Lee un archivo de clientes y retorna una lista de objetos Cliente.
     *
     * Formato esperado por línea (separado por ";"):
     * nombre;rut;calle;numero;comuna;region;email;numeroTarjeta;tipoTarjeta;vencimiento
     *
     * @param rutaArchivo Ruta del archivo .txt a leer
     * @return Lista de clientes creados a partir del archivo
     * @throws IOException Si ocurre un problema al leer el archivo
     */
    public static List<Cliente> leerClientes(String rutaArchivo) throws IOException {

        List<Cliente> clientes = new ArrayList<>();

        // 2.1.1 Abrir el archivo con try-with-resources para asegurar el cierre
        try (BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;
            int numeroLinea = 0;

            // 2.1.2 Leer línea por línea hasta el final del archivo
            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                // 2.1.3 Ignorar líneas vacías o comentarios (que empiecen con #)
                if (linea.isBlank() || linea.trim().startsWith("#")) {
                    continue;
                }

                String[] campos = linea.split(SEPARADOR);
                if (campos.length < 10) {
                    System.out.println("Linea " + numeroLinea + " de clientes.txt tiene formato incompleto, se omite.");
                    continue;
                }

                try {
                    // 2.1.4 Construir el Rut (puede lanzar RutInvalidoException)
                    Rut rut = new Rut(campos[1].trim());

                    // 2.1.5 Construir la Direccion
                    Direccion direccion = new Direccion(
                            campos[2].trim(),
                            Integer.parseInt(campos[3].trim()),
                            campos[4].trim(),
                            campos[5].trim()
                    );

                    // 2.1.6 Construir la Tarjeta
                    Tarjeta tarjeta = new Tarjeta(
                            campos[7].trim(),
                            campos[8].trim(),
                            campos[9].trim()
                    );

                    // 2.1.7 Construir el Cliente y agregarlo a la lista
                    Cliente cliente = new Cliente(
                            campos[0].trim(),
                            rut,
                            direccion,
                            campos[6].trim(),
                            tarjeta
                    );
                    clientes.add(cliente);

                } catch (RutInvalidoException ex) {
                    // 2.1.8 Si el RUT no es válido, se informa y se omite esa línea
                    System.out.println("Linea " + numeroLinea + " de clientes.txt tiene un RUT invalido: " + ex.getMessage());
                }
            }
        }

        return clientes;
    }

    // =========================================================
    // 3.0 Lectura de productos.txt
    // =========================================================

    /**
     * 3.1 Lee un archivo de productos y retorna un mapa indexado por código.
     *
     * Formato esperado por línea (separado por ";"):
     * codigo;nombre;precio;stock;categoria
     *
     * @param rutaArchivo Ruta del archivo .txt a leer
     * @return Mapa de productos, indexado por su código
     * @throws IOException Si ocurre un problema al leer el archivo
     */
    public static Map<String, Producto> leerProductos(String rutaArchivo) throws IOException {

        // 3.1.1 Usar LinkedHashMap para conservar el orden del archivo
        Map<String, Producto> productos = new LinkedHashMap<>();

        try (BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                if (linea.isBlank() || linea.trim().startsWith("#")) {
                    continue;
                }

                String[] campos = linea.split(SEPARADOR);
                if (campos.length < 5) {
                    System.out.println("Linea " + numeroLinea + " de productos.txt tiene formato incompleto, se omite.");
                    continue;
                }

                try {
                    // 3.1.2 Construir el Producto a partir de los campos
                    Producto producto = new Producto(
                            campos[0].trim(),
                            campos[1].trim(),
                            Double.parseDouble(campos[2].trim()),
                            Integer.parseInt(campos[3].trim()),
                            campos[4].trim()
                    );
                    // 3.1.3 Agregar al mapa usando el código como clave
                    productos.put(producto.getCodigo(), producto);

                } catch (NumberFormatException ex) {
                    System.out.println("Linea " + numeroLinea + " de productos.txt tiene un numero invalido, se omite.");
                }
            }
        }

        return productos;
    }
}
