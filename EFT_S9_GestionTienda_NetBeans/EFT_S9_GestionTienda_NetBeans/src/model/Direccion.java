package model;

/**
 * Clase que representa la dirección física de una persona.
 *
 * **Se relaciona con Persona mediante composición: cada Persona
 * contiene un objeto Direccion, y ese objeto no tiene sentido de
 * existir de forma independiente fuera de una Persona.**
 *
 * @author Nicolás Vargas
 */
public class Direccion {

    // 1.0 Atributos privados
    /** 1.1 Nombre de la calle */
    private String calle;

    /** 1.2 Numeración de la calle */
    private int numero;

    /** 1.3 Comuna */
    private String comuna;

    /** 1.4 Región */
    private String region;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     *
     * @param calle  Nombre de la calle
     * @param numero Numeración
     * @param comuna Comuna
     * @param region Región
     */
    public Direccion(String calle, int numero, String comuna, String region) {
        // 2.1.1 Asignar atributos
        this.calle = calle;
        this.numero = numero;
        this.comuna = comuna;
        this.region = region;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public Direccion() {
        // 2.2.1 Valores por defecto
        this.calle = "";
        this.numero = 0;
        this.comuna = "";
        this.region = "";
    }

    // =========================================================
    // 3.0 Getters
    // =========================================================

    /** 3.1 Retorna la calle. @return Calle */
    public String getCalle() {
        return calle;
    }

    /** 3.2 Retorna el número. @return Número */
    public int getNumero() {
        return numero;
    }

    /** 3.3 Retorna la comuna. @return Comuna */
    public String getComuna() {
        return comuna;
    }

    /** 3.4 Retorna la región. @return Región */
    public String getRegion() {
        return region;
    }

    // =========================================================
    // 4.0 Setters
    // =========================================================

    /** 4.1 Establece la calle. @param calle Calle */
    public void setCalle(String calle) {
        this.calle = calle;
    }

    /** 4.2 Establece el número. @param numero Número */
    public void setNumero(int numero) {
        this.numero = numero;
    }

    /** 4.3 Establece la comuna. @param comuna Comuna */
    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    /** 4.4 Establece la región. @param region Región */
    public void setRegion(String region) {
        this.region = region;
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Retorna una representación legible de la dirección.
     *
     * @return Cadena con calle, número, comuna y región
     */
    @Override
    public String toString() {
        return calle + " " + numero + ", " + comuna + ", " + region;
    }
}
