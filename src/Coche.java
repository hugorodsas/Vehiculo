public class Coche extends Vehiculo {
    private int numPuertas;

    public Coche(String marca, String modelo, int anio,int munPuertas) {
        super(marca, modelo, anio);
        this.numPuertas = munPuertas;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("--Numero de puertas: " + numPuertas);
    }
}
