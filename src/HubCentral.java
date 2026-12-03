import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HubCentral {
    private final List<Controlable> dispositivos = new ArrayList<>();

    public void agregarDispositivo(Controlable dispositivo) {
        if (dispositivo == null) {
            throw new IllegalArgumentException("El dispositivo no puede ser nulo.");
        }
        dispositivos.add(dispositivo);
    }

    public List<Controlable> getDispositivos() {
        return Collections.unmodifiableList(dispositivos);
    }

    public void enviarComandoATodos(String comando) {
        System.out.println("\n--- Enviando comando global: \"" + comando + "\" ---");
        for (Controlable dispositivo : dispositivos) {
            dispositivo.ejecutarAccion(comando);
        }
    }

    public void mostrarEstados() {
        System.out.println("\n=== Estado de Artefactos en el Hub Central ===");
        for (Controlable dispositivo : dispositivos) {
            System.out.println(" - " + dispositivo.getEstadoActual());
        }
    }
}