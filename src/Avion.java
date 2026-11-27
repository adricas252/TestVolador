public class Avion implements Volador {
    private final String modelo;

    public Avion(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public void volar() {
        System.out.println("El avión " + modelo + " asciende por los cielos.");
    }

    @Override
    public void aterrizar() {
        System.out.println("El avión " + modelo + " está a punto de aterrizar.");
    }
}
