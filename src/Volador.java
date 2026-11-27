public interface Volador {

    int ALTURA_MAXIMA_METROS = 12000;

    void volar();

    default void aterrizar() {
        anunciar("Aterrizando de forma segura.");
    }

    default void despegar() {
        anunciar("Iniciando el despegue.");
    }

    static String descripcion() {
        return "Algo volador es cualquier entidad que puede desplazarse en el aire.";
    }

    private void anunciar(String mensaje) {
        System.out.println("[Volador]" + mensaje);
    }
}
