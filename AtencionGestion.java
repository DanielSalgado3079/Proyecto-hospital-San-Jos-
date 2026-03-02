/**
 * Clase de gestión/dependencia encargada de procesar el ingreso
 * de los pacientes y asignarlos a un pabellón según su EPS.
 */
public class AtencionGestion {

    /**
     * Procesa el ingreso de un paciente y lo envía al pabellón correspondiente.
     * <p>
     * ✅ CORRECCIÓN: se usaba {@code ==} para comparar Strings (compara referencias,
     * no contenido). En Java SIEMPRE se debe usar {@code .equals()} o
     * {@code .equalsIgnoreCase()} para comparar el valor de un String.
     * <p>
     * ✅ CORRECCIÓN: los nombres de pabellón ahora coinciden con el ejemplo
     * del enunciado: "Pabellón A (Norte)", "Pabellón B (Sur)", etc.
     *
     * @param pacienteNuevo paciente que ingresa al hospital
     * @return mensaje con el pabellón asignado
     */
    public String procesarIngreso(Paciente pacienteNuevo) {
        String mensaje;

        switch (pacienteNuevo.getEPS()) {
            case "Sanitas":
                mensaje = "Nuevo paciente ingresando: El paciente " + pacienteNuevo.getNombre()
                        + " ha sido enviado al Pabellón A (Norte)";
                break;
            case "Sura":
                mensaje = "Nuevo paciente ingresando: El paciente " + pacienteNuevo.getNombre()
                        + " ha sido enviado al Pabellón B (Sur)";
                break;
            case "Nueva EPS":
                mensaje = "Nuevo paciente ingresando: El paciente " + pacienteNuevo.getNombre()
                        + " ha sido enviado al Pabellón C (Este)";
                break;
            case "Compensar":
                mensaje = "Nuevo paciente ingresando: El paciente " + pacienteNuevo.getNombre()
                        + " ha sido enviado al Pabellón D (Oeste)";
                break;
            default:
                mensaje = "Nuevo paciente ingresando: EPS '" + pacienteNuevo.getEPS()
                        + "' no registrada. El paciente " + pacienteNuevo.getNombre()
                        + " fue enviado a Recepción General.";
                break;
        }

        System.out.println(mensaje);
        return mensaje;
    }
}
