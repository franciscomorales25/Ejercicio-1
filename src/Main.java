
public class Main {
    public static void main(String[] args) {
        Coche coche1 = new Coche("Toyota", "Yaris", "Rojo");

        coche1.mostrarInformacion(); // Estado inicial

        coche1.arrancar();
        coche1.mostrarInformacion(); // Después de arrancar

        coche1.apagar();
        coche1.mostrarInformacion(); // Después de apagar
    }
}