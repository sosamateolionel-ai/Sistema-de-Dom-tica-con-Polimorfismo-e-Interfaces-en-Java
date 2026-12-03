import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        HubCentral hub = new HubCentral();

        List<Controlable> artefactos = new ArrayList<>();
        artefactos.add(new FocoInteligente("Living Principal"));
        artefactos.add(new AireAcondicionado("Dormitorio", 24));
        artefactos.add(new PersianaMotorizada("Ventanal Balcón"));

        for (Controlable artefacto : artefactos) {
            hub.agregarDispositivo(artefacto);
        }

        hub.mostrarEstados();

        hub.enviarComandoATodos("ENCENDER");
        hub.enviarComandoATodos("APAGAR");

        System.out.println("\n--- Ajustes específicos por artefacto ---");
        artefactos.get(0).ejecutarAccion("BRILLO:85");
        artefactos.get(1).ejecutarAccion("TEMP:21");
        artefactos.get(2).ejecutarAccion("APERTURA:60");

        hub.mostrarEstados();
    }
}