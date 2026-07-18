package model;

import interfaces.Registrable;

/**
 * Subclase que representa a un empleado de la tienda.
 * Hereda de Persona e implementa Registrable.
 *
 * @author Nicolás Vargas
 * @see Persona
 * @see Registrable
 */
public class Empleado extends Persona implements Registrable {

    // 1.0 Atributos privados propios
    /** 1.1 Cargo que ocupa el empleado */
    private String cargo;

    /** 1.2 Sueldo mensual del empleado */
    private double sueldo;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     *
     * @param nombre    Nombre del empleado
     * @param rut       RUT ya validado
     * @param direccion Dirección del empleado
     * @param cargo     Cargo que ocupa
     * @param sueldo    Sueldo mensual
     */
    public Empleado(String nombre, Rut rut, Direccion direccion, String cargo, double sueldo) {
        // 2.1.1 Llamar al constructor de la superclase Persona
        super(nombre, rut, direccion);
        // 2.1.2 Asignar atributos propios
        this.cargo = cargo;
        this.sueldo = sueldo;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public Empleado() {
        // 2.2.1 Llamar al constructor vacío del padre
        super();
        this.cargo = "";
        this.sueldo = 0.0;
    }

    // =========================================================
    // 3.0 Getters y Setters
    // =========================================================

    /** 3.1 Retorna el cargo. @return Cargo del empleado */
    public String getCargo() {
        return cargo;
    }

    /** 3.2 Establece el cargo. @param cargo Cargo del empleado */
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    /** 3.3 Retorna el sueldo. @return Sueldo mensual */
    public double getSueldo() {
        return sueldo;
    }

    /** 3.4 Establece el sueldo. @param sueldo Sueldo mensual */
    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    // =========================================================
    // 4.0 Implementación del contrato Registrable
    // =========================================================

    /**
     * 4.1 Implementa registrar() exigido por Registrable.
     */
    @Override
    public void registrar() {
        // 4.1.1 Confirmar el registro del empleado por consola
        System.out.println("Empleado registrado correctamente: " + getNombre());
    }

    /**
     * 4.2 Implementa mostrarDatos() exigido por Registrable.
     */
    @Override
    public void mostrarDatos() {
        // 4.2.1 Mostrar información específica del empleado
        System.out.println("[EMPLEADO] " + super.toString()
                         + " | Cargo: " + cargo
                         + " | Sueldo: $" + sueldo);
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Sobrescribe toString() de la superclase.
     *
     * @return Cadena con información completa del empleado
     */
    @Override
    public String toString() {
        // 5.1.1 Usar toString() del padre y agregar atributos propios
        return super.toString()
             + " | Cargo: " + cargo
             + " | Sueldo: $" + sueldo;
    }
}
