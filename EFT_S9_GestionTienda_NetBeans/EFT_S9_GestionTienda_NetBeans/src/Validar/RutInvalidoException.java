package Validar;

/**
 * Excepción personalizada que se lanza cuando un RUT ingresado no
 * cumple con el formato esperado o su dígito verificador no
 * corresponde al cálculo del algoritmo módulo 11.
 *
 * @author Nicolás Vargas
 */
public class RutInvalidoException extends Exception {

    /**
     * 1.0 Constructor que recibe un mensaje descriptivo del error.
     *
     * @param mensaje Descripción del motivo por el cual el RUT es inválido
     */
    public RutInvalidoException(String mensaje) {
        // 1.1 Delegar el mensaje a la superclase Exception
        super(mensaje);
    }
}
