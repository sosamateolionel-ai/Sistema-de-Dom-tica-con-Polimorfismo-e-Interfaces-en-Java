public class FocoInteligente implements Controlable {
    private final String nombre;
    private boolean encendido;
    private int brillo; // 0 a 100

    public FocoInteligente(String nombre) {
        this.nombre = nombre;
        this.encendido = false;
        this.brillo = 75;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public String getEstadoActual() {
        return String.format("Foco '%s' -> %s (Brillo: %d%%)",
                nombre, encendido ? "ENCENDIDO" : "APAGADO", brillo);
    }

    @Override
    public void ejecutarAccion(String comando) {
        if (comando == null || comando.isBlank()) {
            return;
        }
        String cmd = comando.trim().toUpperCase();

        if (cmd.equals("ENCENDER") || cmd.equals("ACTIVAR")) {
            encendido = true;
            if (brillo == 0) {
                brillo = 50;
            }
            System.out.println("[Foco - " + nombre + "] Encendido al " + brillo + "%.");
        } else if (cmd.equals("APAGAR") || cmd.equals("DESACTIVAR")) {
            encendido = false;
            System.out.println("[Foco - " + nombre + "] Apagado.");
        } else if (cmd.startsWith("BRILLO:")) {
            try {
                int valor = Integer.parseInt(cmd.substring("BRILLO:".length()).trim());
                brillo = Math.max(0, Math.min(100, valor));
                encendido = brillo > 0;
                System.out.println("[Foco - " + nombre + "] Brillo ajustado a " + brillo + "%.");
            } catch (NumberFormatException e) {
                System.out.println("[Foco - " + nombre + "] Comando de brillo inválido: " + comando);
            }
        } else {
            System.out.println("[Foco - " + nombre + "] Comando no reconocido (" + comando + ").");
        }
    }
}