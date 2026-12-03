public class AireAcondicionado implements Controlable {
    private final String nombre;
    private boolean encendido;
    private int temperaturaObjetivo; // °C (16 a 30)

    public AireAcondicionado(String nombre, int temperaturaInicial) {
        this.nombre = nombre;
        this.encendido = false;
        this.temperaturaObjetivo = Math.max(16, Math.min(30, temperaturaInicial));
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public String getEstadoActual() {
        return String.format("Aire '%s' -> %s (Objetivo: %d°C)",
                nombre, encendido ? "ENCENDIDO" : "APAGADO", temperaturaObjetivo);
    }

    @Override
    public void ejecutarAccion(String comando) {
        if (comando == null || comando.isBlank()) {
            return;
        }
        String cmd = comando.trim().toUpperCase();

        if (cmd.equals("ENCENDER") || cmd.equals("ACTIVAR")) {
            encendido = true;
            System.out.println("[Aire - " + nombre + "] Encendido a " + temperaturaObjetivo + "°C.");
        } else if (cmd.equals("APAGAR") || cmd.equals("DESACTIVAR")) {
            encendido = false;
            System.out.println("[Aire - " + nombre + "] Apagado.");
        } else if (cmd.startsWith("TEMP:")) {
            try {
                int temp = Integer.parseInt(cmd.substring("TEMP:".length()).trim());
                temperaturaObjetivo = Math.max(16, Math.min(30, temp));
                encendido = true;
                System.out.println("[Aire - " + nombre + "] Temperatura fijada en " + temperaturaObjetivo + "°C.");
            } catch (NumberFormatException e) {
                System.out.println("[Aire - " + nombre + "] Comando de temperatura inválido: " + comando);
            }
        } else {
            System.out.println("[Aire - " + nombre + "] Comando no reconocido (" + comando + ").");
        }
    }
}