package practicasPSP2DAM.UT2.Hilos1.Ejercicio3;

// Clase HiloIngresarDinero
public class HiloIngresarDinero extends Thread {
    private CuentaBancaria cuenta;
    private String nombre;
    private int cantidad;
    
    // Constructor de la clase
    HiloIngresarDinero (CuentaBancaria micuenta, String nombre, int cantidad){
        this.cuenta = micuenta;
        this.nombre = nombre;
        this.cantidad = cantidad;
    }
    
    public void run() {
        cuenta.ingresarDinero(nombre, cantidad);
    }
}