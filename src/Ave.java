public class Ave implements Volador {
    private final String especie;

    public Ave(String especie) {
        this.especie = especie;
    }

    @Override
    public void volar() {
        System.out.println("El ave (" + especie + ") se encuentra volando en el cielo.");
    }
}
