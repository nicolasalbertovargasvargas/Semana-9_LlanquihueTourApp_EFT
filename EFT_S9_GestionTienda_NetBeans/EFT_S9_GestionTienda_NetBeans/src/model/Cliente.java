package model;

import interfaces.Registrable;

/**
 * Subclase que representa a un cliente de la tienda.
 * Hereda de Persona e implementa Registrable.
 *
 * @author Nicolás Vargas
 * @see Persona
 * @see Registrable
 */
public class Cliente extends Persona implements Registrable {

    // 1.0 Atributos privados propios
    /** 1.1 Correo electrónico del cliente */
    private String email;

    /** 1.2 Tarjeta de pago asociada al cliente (composición) */
    private Tarjeta tarjeta;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     * Usa super() para inicializar los atributos heredados de Persona.
     *
     * @param nombre    Nombre del cliente
     * @param rut       RUT ya validado
     * @param direccion Dirección del cliente
     * @param email     Correo electrónico
     * @param tarjeta   Tarjeta de pago asociada
     */
    public Cliente(String nombre, Rut rut, Direccion direccion, String email, Tarjeta tarjeta) {
        // 2.1.1 Llamar al constructor de la superclase Persona
        super(nombre, rut, direccion);
        // 2.1.2 Asignar atributos propios
        this.email = email;
        this.tarjeta = tarjeta;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public Cliente() {
        // 2.2.1 Llamar al constructor vacío del padre
        super();
        this.email = "";
        this.tarjeta = new Tarjeta();
    }

    // =========================================================
    // 3.0 Getters y Setters
    // =========================================================

    /** 3.1 Retorna el correo. @return Correo electrónico */
    public String getEmail() {
        return email;
    }

    /** 3.2 Establece el correo. @param email Correo electrónico */
    public void setEmail(String email) {
        this.email = email;
    }

    /** 3.3 Retorna la tarjeta. @return Objeto Tarjeta */
    public Tarjeta getTarjeta() {
        return tarjeta;
    }

    /** 3.4 Establece la tarjeta. @param tarjeta Objeto Tarjeta */
    public void setTarjeta(Tarjeta tarjeta) {
        this.tarjeta = tarjeta;
    }

    // =========================================================
    // 4.0 Implementación del contrato Registrable
    // =========================================================

    /**
     * 4.1 Implementa registrar() exigido por Registrable.
     */
    @Override
    public void registrar() {
        // 4.1.1 Confirmar el registro del cliente por consola
        System.out.println("Cliente registrado correctamente: " + getNombre());
    }

    /**
     * 4.2 Implementa mostrarDatos() exigido por Registrable.
     */
    @Override
    public void mostrarDatos() {
        // 4.2.1 Mostrar información específica del cliente
        System.out.println("[CLIENTE] " + super.toString()
                         + " | Email: " + email
                         + " | Tarjeta: " + tarjeta);
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Sobrescribe toString() de la superclase.
     *
     * @return Cadena con información completa del cliente
     */
    @Override
    public String toString() {
        // 5.1.1 Usar toString() del padre y agregar atributos propios
        return super.toString()
             + " | Email: " + email
             + " | Tarjeta: " + tarjeta;
    }
}
