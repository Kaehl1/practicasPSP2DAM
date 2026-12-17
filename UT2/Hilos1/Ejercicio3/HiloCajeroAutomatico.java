package practicasPSP2DAM.UT2.Hilos1.Ejercicio3;

// Clase Principal
public class HiloCajeroAutomatico {
    public static void main(String[] args){
        // Código de la clase principal
        CuentaBancaria micuenta = new CuentaBancaria();
        HiloIngresarDinero hilo1 = new HiloIngresarDinero(micuenta, "Padre", 200);
        HiloIngresarDinero hilo2 = new HiloIngresarDinero(micuenta, "Hijo 1", 300);
        HiloSacarDinero hilo3 = new HiloSacarDinero(micuenta, "Madre", 800);
        HiloSacarDinero hilo4 = new HiloSacarDinero(micuenta, "Hijo 2", 800);
        HiloSacarDinero hilo5 = new HiloSacarDinero(micuenta, "Abuelo", 600);
        hilo1.start();
        try {
            hilo1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        hilo3.start();
        try {
            hilo3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        hilo2.start();
        try {
            hilo2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        hilo4.start();
        try {
            hilo4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        hilo5.start();
        try {
            hilo5.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}