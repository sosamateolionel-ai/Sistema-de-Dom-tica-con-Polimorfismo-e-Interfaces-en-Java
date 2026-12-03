public class PersianaMotorizada implements Controlable {
    private final String nombre;
    private int porcentajeApertura; // 0 = cerrada, 100 = abierta

    public PersianaMotorizada(String nombre) {
        this.nombre = nombre;
        this.porcentajeApertura = 0;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public String getEstadoActual() {
        String posicion = porcentajeApertura == 0 ? "CERRADA"
                : (porcentajeApertura == 100 ? "ABIERTA" : "PARCIAL");
        return String.format("Persiana '%s' -> %s (%d%% abierta)",
                nombre, posicion, porcentajeApertura);
    }

    @Override
    public void ejecutarAccion(String comando) {
        if (comando == null || comando.isBlank()) {
            return;
        }
        String cmd = comando.trim().toUpperCase();

        if (cmd.equals("ABRIR") || cmd.equals("ENCENDER")) {
            porcentajeApertura = 100;
            System.out.println("[Persiana - " + nombre + "] Abierta al 100%.");
        } else if (cmd.equals("CERRAR") || cmd.equals("APAGAR")) {
            porcentajeApertura = 0;
            System.out.println("[Persiana - " + nombre + "] Cerrada al 0%.");
        } else if (cmd.startsWith("APERTURA:")) {
            try {
                int pct = Integer.parseInt(cmd.substring("APERTURA:".length()).trim());
                porcentajeApertura = Math.max(0, Math.min(100, pct));
                System.out.println("[Persiana - " + nombre + "] Apertura ajustada al " + porcentajeApertura + "%.");
            } catch (NumberFormatException e) {
                System.out.println("[Persiana - " + nombre + "] Comando de apertura inválido: " + comando);
            }
        } else {
            System.out.println("[Persiana - " + nombre + "] Comando no reconocido (" + comando + ").");
        }
    }
}