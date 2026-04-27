public class Main {
    public static void main(String[] args) {
        Animal perro1 = new Perro("firulais", 4, "Juancho polo", "caramelo");
        Animal gato1 = new Gato("Solovino", 3, "Hernan", true);
        Animal ave1 = new Ave("Gaviota", 1, "Maria", 2000);
        Animal conejo1 = new Conejo("Bugs", 5, "Warner");

        perro1.imprimirFicha();
        gato1.imprimirFicha();
        ave1.imprimirFicha();
        conejo1.imprimirFicha();

        if (perro1 instanceof Vacunable) {
            Vacunable v = (Vacunable) perro1;
            v.registrarVacuna("rabia");
            v.registrarVacuna("parvovirus");
            System.out.println("vacunas: " + v.getVacunasAplicadas());

        }

        if (gato1 instanceof Vacunable) {
            Vacunable v = (Vacunable) gato1;
            v.registrarVacuna("leucemia");
            v.registrarVacuna("moquillo");
            System.out.println("vacunas: " + v.getVacunasAplicadas());
        }

        Asegurable[] asegurables = {
                (Asegurable) perro1,
                (Asegurable) gato1,
                new Clinica("vetCare", "Carrera 12 #34 -850N","vetCare01")
        };

        for (Asegurable a : asegurables) {
            System.out.println("Numero de poliza" + a.obtenerNumeroPoliza());
            System.out.println("Prima: $" + a.calcularPrimaSeguro());
        }

    }
}