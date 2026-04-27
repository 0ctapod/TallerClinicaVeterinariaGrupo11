import java.util.ArrayList;
import java.util.List;

public class Gato extends Animal implements Vacunable, Asegurable {

    private boolean esEstirilizado;
    private List<String> vacunas = new ArrayList<>();
    private String numeroPoliza = "POL-GATO-" + nombre;

    public Gato (String nombre, int edad, String propietario, boolean esEstirilizado) {
        super(nombre, edad, propietario);
        this.esEstirilizado = esEstirilizado;
    }

    @Override
    public double calcularCostoConsulta() {
        double base = 38000;
        return base;
    }

    @Override
    public void registrarVacuna(String nombre) {
        vacunas.add(nombre);
    }

    @Override
    public int getVacunasAplicadas() {
        System.out.println(vacunas);
        return vacunas.size();
    }

    @Override
    public double calcularPrimaSeguro() {
        if (esEstirilizado) {
            return 120000;
        }
        return 200000;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "Poliza #: " + numeroPoliza;
    }
}
