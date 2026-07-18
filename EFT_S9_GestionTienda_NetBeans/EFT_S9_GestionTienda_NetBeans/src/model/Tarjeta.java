package model;

/**
 * Clase que representa una tarjeta de pago asociada a un cliente.
 *
 * **Se relaciona con Cliente mediante composición: una tarjeta no
 * tiene sentido de existir sin el cliente al que pertenece.**
 *
 * @author Nicolás Vargas
 */
public class Tarjeta {

    // 1.0 Atributos privados
    /** 1.1 Número de la tarjeta (se almacena enmascarado por seguridad) */
    private String numeroEnmascarado;

    /** 1.2 Tipo de tarjeta: "Credito" o "Debito" */
    private String tipo;

    /** 1.3 Fecha de vencimiento en formato MM/AA */
    private String fechaVencimiento;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     * El número recibido se enmascara automáticamente, dejando
     * visibles solo los últimos 4 dígitos.
     *
     * @param numeroCompleto   Número completo de la tarjeta
     * @param tipo             Tipo de tarjeta ("Credito" o "Debito")
     * @param fechaVencimiento Fecha de vencimiento (MM/AA)
     */
    public Tarjeta(String numeroCompleto, String tipo, String fechaVencimiento) {
        // 2.1.1 Enmascarar el número antes de almacenarlo
        this.numeroEnmascarado = enmascarar(numeroCompleto);
        // 2.1.2 Asignar el resto de los atributos
        this.tipo = tipo;
        this.fechaVencimiento = fechaVencimiento;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public Tarjeta() {
        // 2.2.1 Valores por defecto
        this.numeroEnmascarado = "";
        this.tipo = "";
        this.fechaVencimiento = "";
    }

    // =========================================================
    // 3.0 Enmascarado del número de tarjeta
    // =========================================================

    /**
     * 3.1 Enmascara el número de tarjeta dejando solo los últimos 4 dígitos visibles.
     *
     * @param numeroCompleto Número completo de la tarjeta
     * @return Número enmascarado (ej: "**** **** **** 1234")
     */
    private String enmascarar(String numeroCompleto) {
        // 3.1.1 Validar longitud mínima antes de enmascarar
        if (numeroCompleto == null || numeroCompleto.length() < 4) {
            return "**** **** **** ****";
        }
        // 3.1.2 Tomar los últimos 4 dígitos
        String ultimosCuatro = numeroCompleto.substring(numeroCompleto.length() - 4);
        return "**** **** **** " + ultimosCuatro;
    }

    // =========================================================
    // 4.0 Getters
    // =========================================================

    /** 4.1 Retorna el número enmascarado. @return Número enmascarado */
    public String getNumeroEnmascarado() {
        return numeroEnmascarado;
    }

    /** 4.2 Retorna el tipo de tarjeta. @return Tipo de tarjeta */
    public String getTipo() {
        return tipo;
    }

    /** 4.3 Retorna la fecha de vencimiento. @return Fecha de vencimiento */
    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Retorna una representación legible de la tarjeta.
     *
     * @return Cadena con tipo, número enmascarado y vencimiento
     */
    @Override
    public String toString() {
        return tipo + " " + numeroEnmascarado + " (Vence: " + fechaVencimiento + ")";
    }
}
