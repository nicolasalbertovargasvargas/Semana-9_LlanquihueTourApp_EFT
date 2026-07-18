package interfaces;

/**
 * Interfaz que define el contrato común para todas las entidades
 * que deben poder registrarse y mostrar sus datos dentro del sistema.
 *
 * **Cualquier clase que implemente Registrable puede ser tratada de
 * forma unificada dentro de una colección polimórfica
 * (List<Registrable>), sin importar su jerarquía de origen.**
 *
 * @author Nicolás Vargas
 */
public interface Registrable {

    /**
     * 1.0 Registra la entidad en el sistema (por ejemplo, imprime un
     * mensaje de confirmación o marca la entidad como registrada).
     */
    void registrar();

    /**
     * 2.0 Muestra por consola los datos relevantes de la entidad.
     */
    void mostrarDatos();
}
