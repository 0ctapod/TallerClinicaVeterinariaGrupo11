public class Conejo extends Animal {

    public Conejo(String nombre, int edad, String propietario) {
        super(nombre, edad, propietario);
    }

    @Override
    public double calcularCostoConsulta() {
        return 35000;
    }
}
