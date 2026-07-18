package model;

/**
 * Clase base que representa a una persona dentro del sistema.
 *
 * **Concentra los atributos comunes (nombre, rut y dirección) que
 * comparten las distintas personas del sistema. Se relaciona con
 * Rut y Direccion mediante composición. Las subclases Cliente,
 * Empleado y Proveedor heredan de esta clase y además implementan
 * Registrable para integrarse a la colección polimórfica del
 * sistema.**
 *
 * @author Nicolás Vargas
 */
public class Persona {

    // 1.0 Atributos privados
    /** 1.1 Nombre completo de la persona */
    private String nombre;

    /** 1.2 RUT validado de la persona (composición) */
    private Rut rut;

    /** 1.3 Dirección de la persona (composición) */
    private Direccion direccion;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     *
     * @param nombre    Nombre completo
     * @param rut       RUT ya validado
     * @param direccion Dirección de la persona
     */
    public Persona(String nombre, Rut rut, Direccion direccion) {
        // 2.1.1 Asignar nombre
        this.nombre = nombre;
        // 2.1.2 Asignar el objeto Rut (composición)
        this.rut = rut;
        // 2.1.3 Asignar el objeto Direccion (composición)
        this.direccion = direccion;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public Persona() {
        // 2.2.1 Valores por defecto
        this.nombre = "";
        this.rut = null;
        this.direccion = new Direccion();
    }

    // =========================================================
    // 3.0 Getters
    // =========================================================

    /** 3.1 Retorna el nombre. @return Nombre completo */
    public String getNombre() {
        return nombre;
    }

    /** 3.2 Retorna el RUT. @return Objeto Rut */
    public Rut getRut() {
        return rut;
    }

    /** 3.3 Retorna la dirección. @return Objeto Direccion */
    public Direccion getDireccion() {
        return direccion;
    }

    // =========================================================
    // 4.0 Setters
    // =========================================================

    /** 4.1 Establece el nombre. @param nombre Nombre completo */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** 4.2 Establece el RUT. @param rut Objeto Rut */
    public void setRut(Rut rut) {
        this.rut = rut;
    }

    /** 4.3 Establece la dirección. @param direccion Objeto Direccion */
    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Retorna una representación legible de la persona.
     *
     * @return Cadena con nombre, RUT y dirección
     */
    @Override
    public String toString() {
        // 5.1.1 Formato base heredable por las subclases
        return "Nombre: " + nombre
             + " | RUT: " + rut
             + " | Direccion: " + direccion;
    }
}
