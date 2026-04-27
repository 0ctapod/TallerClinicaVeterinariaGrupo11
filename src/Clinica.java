public class Clinica implements Asegurable {
    private String nombre;
    private String direccion;
    private String numeroPoliza = "POL-CLINICA-" + nombre;

    public Clinica(String nombre, String direccion, String numeroPoliza) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.numeroPoliza = numeroPoliza;
    }

    @Override
    public double calcularPrimaSeguro() {
        return 5000000;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "Poliza #: " + numeroPoliza;
    }
}
