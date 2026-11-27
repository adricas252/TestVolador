import jdk.swing.interop.SwingInterOpUtils;

public class MainVolador {
    public static void main(String[] args) {

        System.out.println("Descripción: " + Volador.descripcion());
        System.out.println("Altura máxima (metros): " + Volador.ALTURA_MAXIMA_METROS);
        System.out.println("----------------------------------------------------");

        Volador[] voladores = {
                new Ave("Paloma"),
                new Avion("Hidroavión Plus Ultra")
        };

        for (Volador volador : voladores) {
            volador.despegar();
            volador.volar();
            volador.aterrizar();
            System.out.println("---------------------------------------------------");
        }
    }
}
