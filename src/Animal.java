public abstract class Animal {
    protected String nombre;
    protected int edad;
    protected String propietario;

    public Animal (String nombre, int edad, String propietario) {
        this.nombre = nombre;
        this.edad = edad;
        this.propietario = propietario;
    };

    public abstract double calcularCostoConsulta();

    public void imprimirFicha() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Dueño: " + propietario);
        System.out.println("Costo consulta: " + calcularCostoConsulta() + "\n");
    }
}
