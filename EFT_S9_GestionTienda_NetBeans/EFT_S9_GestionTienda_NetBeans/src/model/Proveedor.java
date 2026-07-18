package model;

import interfaces.Registrable;

/**
 * Subclase que representa a un proveedor externo de la tienda.
 * Hereda de Persona e implementa Registrable.
 *
 * @author Nicolás Vargas
 * @see Persona
 * @see Registrable
 */
public class Proveedor extends Persona implements Registrable {

    // 1.0 Atributos privados propios
    /** 1.1 Nombre de la empresa que representa el proveedor */
    private String empresa;

    /** 1.2 Rubro o especialidad del proveedor */
    private String rubro;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     *
     * @param nombre    Nombre del proveedor
     * @param rut       RUT ya validado
     * @param direccion Dirección del proveedor
     * @param empresa   Empresa que representa
     * @param rubro     Rubro o especialidad
     */
    public Proveedor(String nombre, Rut rut, Direccion direccion, String empresa, String rubro) {
        // 2.1.1 Llamar al constructor de la superclase Persona
        super(nombre, rut, direccion);
        // 2.1.2 Asignar atributos propios
        this.empresa = empresa;
        this.rubro = rubro;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public Proveedor() {
        // 2.2.1 Llamar al constructor vacío del padre
        super();
        this.empresa = "";
        this.rubro = "";
    }

    // =========================================================
    // 3.0 Getters y Setters
    // =========================================================

    /** 3.1 Retorna la empresa. @return Nombre de la empresa */
    public String getEmpresa() {
        return empresa;
    }

    /** 3.2 Establece la empresa. @param empresa Nombre de la empresa */
    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    /** 3.3 Retorna el rubro. @return Rubro o especialidad */
    public String getRubro() {
        return rubro;
    }

    /** 3.4 Establece el rubro. @param rubro Rubro o especialidad */
    public void setRubro(String rubro) {
        this.rubro = rubro;
    }

    // =========================================================
    // 4.0 Implementación del contrato Registrable
    // =========================================================

    /**
     * 4.1 Implementa registrar() exigido por Registrable.
     */
    @Override
    public void registrar() {
        // 4.1.1 Confirmar el registro del proveedor por consola
        System.out.println("Proveedor registrado correctamente: " + getNombre());
    }

    /**
     * 4.2 Implementa mostrarDatos() exigido por Registrable.
     */
    @Override
    public void mostrarDatos() {
        // 4.2.1 Mostrar información específica del proveedor
        System.out.println("[PROVEEDOR] " + super.toString()
                         + " | Empresa: " + empresa
                         + " | Rubro: " + rubro);
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Sobrescribe toString() de la superclase.
     *
     * @return Cadena con información completa del proveedor
     */
    @Override
    public String toString() {
        // 5.1.1 Usar toString() del padre y agregar atributos propios
        return super.toString()
             + " | Empresa: " + empresa
             + " | Rubro: " + rubro;
    }
}
