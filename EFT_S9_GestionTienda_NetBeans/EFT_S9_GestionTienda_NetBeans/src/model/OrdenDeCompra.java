package model;

import interfaces.Registrable;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa una orden de compra generada por un cliente.
 *
 * **Se relaciona con Cliente y Producto mediante composición: una
 * OrdenDeCompra contiene un Cliente y una lista de Producto, y no
 * tiene sentido de existir sin esos objetos.**
 *
 * @author Nicolás Vargas
 */
public class OrdenDeCompra implements Registrable {

    // 1.0 Atributos privados
    /** 1.1 Número correlativo de la orden */
    private int numeroOrden;

    /** 1.2 Cliente que realiza la compra (composición) */
    private Cliente cliente;

    /** 1.3 Lista de productos incluidos en la orden (composición) */
    private List<Producto> productos;

    /** 1.4 Fecha de la orden en formato dd/mm/aaaa */
    private String fecha;

    /** 1.5 Estado de la orden: "Pendiente", "Pagada" o "Anulada" */
    private String estado;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     *
     * @param numeroOrden Número correlativo de la orden
     * @param cliente     Cliente que realiza la compra
     * @param productos   Lista de productos de la orden
     * @param fecha       Fecha de la orden
     */
    public OrdenDeCompra(int numeroOrden, Cliente cliente, List<Producto> productos, String fecha) {
        // 2.1.1 Asignar atributos
        this.numeroOrden = numeroOrden;
        this.cliente = cliente;
        this.productos = new ArrayList<>(productos);
        this.fecha = fecha;
        // 2.1.2 Toda orden nueva comienza en estado "Pendiente"
        this.estado = "Pendiente";
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public OrdenDeCompra() {
        // 2.2.1 Valores por defecto
        this.numeroOrden = 0;
        this.cliente = null;
        this.productos = new ArrayList<>();
        this.fecha = "";
        this.estado = "Pendiente";
    }

    // =========================================================
    // 3.0 Getters y Setters
    // =========================================================

    /** 3.1 Retorna el número de orden. @return Número correlativo */
    public int getNumeroOrden() {
        return numeroOrden;
    }

    /** 3.2 Retorna el cliente. @return Cliente asociado */
    public Cliente getCliente() {
        return cliente;
    }

    /** 3.3 Retorna la lista de productos. @return Lista de productos */
    public List<Producto> getProductos() {
        return productos;
    }

    /** 3.4 Retorna la fecha. @return Fecha de la orden */
    public String getFecha() {
        return fecha;
    }

    /** 3.5 Retorna el estado. @return Estado de la orden */
    public String getEstado() {
        return estado;
    }

    /** 3.6 Establece el estado. @param estado Nuevo estado de la orden */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    // =========================================================
    // 4.0 Cálculo del total de la orden
    // =========================================================

    /**
     * 4.1 Calcula el total de la orden sumando el precio de todos
     * los productos incluidos.
     *
     * @return Monto total de la orden
     */
    public double calcularTotal() {
        double total = 0.0;
        // 4.1.1 Recorrer la lista de productos y sumar sus precios
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

    // =========================================================
    // 5.0 Implementación del contrato Registrable
    // =========================================================

    /**
     * 5.1 Implementa registrar() exigido por Registrable.
     */
    @Override
    public void registrar() {
        // 5.1.1 Confirmar el registro de la orden por consola
        System.out.println("Orden de compra N° " + numeroOrden + " registrada correctamente.");
    }

    /**
     * 5.2 Implementa mostrarDatos() exigido por Registrable.
     */
    @Override
    public void mostrarDatos() {
        // 5.2.1 Mostrar encabezado de la orden
        System.out.println("[ORDEN DE COMPRA] N°: " + numeroOrden
                         + " | Cliente: " + (cliente != null ? cliente.getNombre() : "N/A")
                         + " | Fecha: " + fecha
                         + " | Estado: " + estado
                         + " | Total: $" + calcularTotal());

        // 5.2.2 Recorrer y mostrar cada producto incluido en la orden
        for (Producto p : productos) {
            System.out.println("      -> " + p);
        }
    }

    // =========================================================
    // 6.0 Método toString
    // =========================================================

    /**
     * 6.1 Retorna una representación legible de la orden.
     *
     * @return Cadena con los datos principales de la orden
     */
    @Override
    public String toString() {
        return "Orden N°" + numeroOrden
             + " | Cliente: " + (cliente != null ? cliente.getNombre() : "N/A")
             + " | Fecha: " + fecha
             + " | Estado: " + estado
             + " | Total: $" + calcularTotal()
             + " | Productos: " + productos.size();
    }
}
