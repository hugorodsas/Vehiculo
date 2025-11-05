public class MainVehiculo {
    public static void main(String[] args) {
        Coche coche = new Coche("Toyota","Corolla", 2004, 4);
        Moto moto = new Moto("Yhamaja", "Brion", 2013, 3);

        coche.mostrarInformacion();
        moto.mostrarInformacion();
    }
}
