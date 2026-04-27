import java.util.ArrayList;
import java.util.List;

public class Perro extends Animal implements Vacunable, Asegurable {

    private String raza;
    private List <String> vacunas = new ArrayList<>();
    private String numeroPoliza = "POL-PERRO-" + nombre;

    public Perro(String nombre, int edad, String propietario, String raza) {
        super(nombre, edad, propietario);
        this.raza = raza;
    }

    @Override
    public double calcularCostoConsulta() {
        double base = 45000;
        double tazaAnual = 3000;

        return base + tazaAnual*edad;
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
        return 80000 * edad;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "Poliza #: " + numeroPoliza;
    }
}
