public class Ave extends Animal {

    private double pesoGramos;

    public Ave (String nombre, int edad, String propietario, double pesoGramos) {
        super(nombre, edad, propietario);
        this.pesoGramos = pesoGramos;
    }
    
    @Override
    public double calcularCostoConsulta() {
        double base = 28000;
        double costoGramo = 500;
        return base + costoGramo * pesoGramos;
    }
}
