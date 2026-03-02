/**
 * Interfaz que define el comportamiento de un médico cirujano.
 * Todo cirujano debe poder verificar su quirófano y tomar una decisión.
 */
public interface ICirujano {

    /**
     * Verifica si el quirófano asignado está disponible.
     *
     * @param disponible estado actual del quirófano
     * @return true si está disponible, false si está ocupado
     */
    boolean verificarQuirofano(boolean disponible);

    /**
     * Toma una decisión de operación según el estado del quirófano.
     */
    void tomarDecision();
}
