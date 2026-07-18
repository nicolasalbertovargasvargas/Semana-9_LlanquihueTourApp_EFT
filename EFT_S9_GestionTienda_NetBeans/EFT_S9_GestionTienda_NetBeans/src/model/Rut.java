package model;

import Validar.RutInvalidoException;

/**
 * Clase que representa un RUT chileno validado.
 *
 * **Encapsula el cuerpo numérico y el dígito verificador, validando
 * ambos en el constructor mediante el algoritmo módulo 11. Si el RUT
 * no es válido, se lanza una excepción personalizada
 * RutInvalidoException en vez de dejar el objeto en un estado
 * inconsistente.**
 *
 * @author Nicolás Vargas
 */
public class Rut {

    // 1.0 Atributos privados
    /** 1.1 Cuerpo numérico del RUT (sin puntos ni dígito verificador) */
    private String cuerpo;

    /** 1.2 Dígito verificador ('0'-'9' o 'K') */
    private char digitoVerificador;

    // =========================================================
    // 2.0 Constructor
    // =========================================================

    /**
     * 2.1 Construye y valida un RUT a partir de su representación en texto.
     *
     * Acepta formatos como "12345678-5", "12.345.678-5" o "123456785".
     *
     * @param rutTexto Texto del RUT a validar
     * @throws RutInvalidoException si el formato o el dígito verificador no son válidos
     */
    public Rut(String rutTexto) throws RutInvalidoException {

        // 2.1.1 Limpiar puntos, guion y espacios, y normalizar a mayúsculas
        String limpio = rutTexto.replace(".", "")
                                 .replace("-", "")
                                 .trim()
                                 .toUpperCase();

        // 2.1.2 Validar longitud mínima
        if (limpio.length() < 2) {
            throw new RutInvalidoException("El RUT '" + rutTexto + "' es demasiado corto.");
        }

        // 2.1.3 Separar cuerpo y dígito verificador ingresado
        String cuerpoIngresado = limpio.substring(0, limpio.length() - 1);
        char dvIngresado = limpio.charAt(limpio.length() - 1);

        // 2.1.4 Validar que el cuerpo contenga solo dígitos
        if (!cuerpoIngresado.matches("\\d+")) {
            throw new RutInvalidoException("El RUT '" + rutTexto + "' contiene caracteres no numéricos en el cuerpo.");
        }

        // 2.1.5 Calcular el dígito verificador esperado y compararlo
        char dvCalculado = calcularDigitoVerificador(cuerpoIngresado);
        if (dvCalculado != dvIngresado) {
            throw new RutInvalidoException("El digito verificador de '" + rutTexto
                    + "' no corresponde. Se esperaba: " + dvCalculado);
        }

        // 2.1.6 RUT válido: asignar atributos
        this.cuerpo = cuerpoIngresado;
        this.digitoVerificador = dvIngresado;
    }

    // =========================================================
    // 3.0 Cálculo del dígito verificador (algoritmo módulo 11)
    // =========================================================

    /**
     * 3.1 Calcula el dígito verificador correspondiente a un cuerpo de RUT.
     *
     * @param cuerpo Cuerpo numérico del RUT
     * @return Dígito verificador calculado ('0'-'9' o 'K')
     */
    private char calcularDigitoVerificador(String cuerpo) {

        int suma = 0;
        int multiplicador = 2;

        // 3.1.1 Recorrer el cuerpo de derecha a izquierda
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            suma += Character.getNumericValue(cuerpo.charAt(i)) * multiplicador;
            multiplicador = (multiplicador == 7) ? 2 : multiplicador + 1;
        }

        // 3.1.2 Aplicar la fórmula del módulo 11
        int resto = 11 - (suma % 11);

        if (resto == 11) {
            return '0';
        } else if (resto == 10) {
            return 'K';
        } else {
            return Character.forDigit(resto, 10);
        }
    }

    // =========================================================
    // 4.0 Getters
    // =========================================================

    /**
     * 4.1 Retorna el cuerpo numérico del RUT.
     *
     * @return Cuerpo del RUT sin dígito verificador
     */
    public String getCuerpo() {
        return cuerpo;
    }

    /**
     * 4.2 Retorna el dígito verificador.
     *
     * @return Dígito verificador
     */
    public char getDigitoVerificador() {
        return digitoVerificador;
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Retorna el RUT formateado con guion (ej: "12345678-5").
     *
     * @return RUT formateado
     */
    @Override
    public String toString() {
        return cuerpo + "-" + digitoVerificador;
    }
}
