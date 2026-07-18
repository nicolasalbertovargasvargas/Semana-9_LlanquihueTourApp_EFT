package model;

import interfaces.Registrable;

/**
 * Clase que representa un producto del catálogo de la tienda.
 * No extiende de Persona porque no representa a una persona, pero
 * sí implementa Registrable directamente, demostrando que el
 * contrato de la interfaz puede ser compartido por clases de
 * orígenes completamente distintos.
 *
 * @author Nicolás Vargas
 * @see Registrable
 */
public class Producto implements Registrable {

    // 1.0 Atributos privados
    /** 1.1 Código único del producto */
    private String codigo;

    /** 1.2 Nombre del producto */
    private String nombre;

    /** 1.3 Precio unitario */
    private double precio;

    /** 1.4 Stock disponible */
    private int stock;

    /** 1.5 Categoría del producto */
    private String categoria;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     *
     * @param codigo    Código único del producto
     * @param nombre    Nombre del producto
     * @param precio    Precio unitario
     * @param stock     Stock disponible
     * @param categoria Categoría del producto
     */
    public Producto(String codigo, String nombre, double precio, int stock, String categoria) {
        // 2.1.1 Asignar atributos
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public Producto() {
        // 2.2.1 Valores por defecto
        this.codigo = "";
        this.nombre = "";
        this.precio = 0.0;
        this.stock = 0;
        this.categoria = "";
    }

    // =========================================================
    // 3.0 Getters y Setters
    // =========================================================

    /** 3.1 Retorna el código. @return Código del producto */
    public String getCodigo() {
        return codigo;
    }

    /** 3.2 Establece el código. @param codigo Código del producto */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /** 3.3 Retorna el nombre. @return Nombre del producto */
    public String getNombre() {
        return nombre;
    }

    /** 3.4 Establece el nombre. @param nombre Nombre del producto */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** 3.5 Retorna el precio. @return Precio unitario */
    public double getPrecio() {
        return precio;
    }

    /** 3.6 Establece el precio. @param precio Precio unitario */
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /** 3.7 Retorna el stock. @return Stock disponible */
    public int getStock() {
        return stock;
    }

    /** 3.8 Establece el stock. @param stock Stock disponible */
    public void setStock(int stock) {
        this.stock = stock;
    }

    /** 3.9 Retorna la categoría. @return Categoría del producto */
    public String getCategoria() {
        return categoria;
    }

    /** 3.10 Establece la categoría. @param categoria Categoría del producto */
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    // =========================================================
    // 4.0 Descontar stock (usado al generar una orden de compra)
    // =========================================================

    /**
     * 4.1 Descuenta unidades del stock disponible.
     *
     * @param cantidad Cantidad de unidades a descontar
     * @return true si había stock suficiente y se descontó; false en caso contrario
     */
    public boolean descontarStock(int cantidad) {
        // 4.1.1 Validar que haya stock suficiente
        if (cantidad <= 0 || cantidad > stock) {
            return false;
        }
        // 4.1.2 Descontar la cantidad solicitada
        stock -= cantidad;
        return true;
    }

    // =========================================================
    // 5.0 Implementación del contrato Registrable
    // =========================================================

    /**
     * 5.1 Implementa registrar() exigido por Registrable.
     */
    @Override
    public void registrar() {
        // 5.1.1 Confirmar el registro del producto por consola
        System.out.println("Producto registrado correctamente: " + nombre);
    }

    /**
     * 5.2 Implementa mostrarDatos() exigido por Registrable.
     * Versión resumida (sin parámetros).
     */
    @Override
    public void mostrarDatos() {
        // 5.2.1 Delegar en la versión sobrecargada, en modo resumido
        mostrarDatos(false);
    }

    /**
     * 5.3 Sobrecarga de mostrarDatos() que permite elegir un nivel
     * de detalle mayor, incluyendo la categoría del producto.
     *
     * **Esta es la sobrecarga de método (mismo nombre, distinta
     * cantidad de parámetros) solicitada en la pauta.**
     *
     * @param detallado Si es true, incluye la categoría en la salida
     */
    public void mostrarDatos(boolean detallado) {
        // 5.3.1 Construir el mensaje base
        String mensaje = "[PRODUCTO] Codigo: " + codigo
                        + " | Nombre: " + nombre
                        + " | Precio: $" + precio
                        + " | Stock: " + stock;

        // 5.3.2 Agregar la categoría solo si se pide el detalle completo
        if (detallado) {
            mensaje += " | Categoria: " + categoria;
        }

        System.out.println(mensaje);
    }

    // =========================================================
    // 6.0 Método toString
    // =========================================================

    /**
     * 6.1 Retorna una representación legible del producto.
     *
     * @return Cadena con todos los atributos del producto
     */
    @Override
    public String toString() {
        return "Codigo: " + codigo
             + " | Nombre: " + nombre
             + " | Precio: $" + precio
             + " | Stock: " + stock
             + " | Categoria: " + categoria;
    }
}
