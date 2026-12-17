package practicasPSP2DAM.UT2.Hilos1.Ejercicio1;

public class HiloParImparEjecutar {
    public static void main(String[] args) {
        Thread hilo1 = new Thread(new HiloParImpar(1), "HiloPar");
        Thread hilo2 = new Thread(new HiloParImpar(2), "HiloImpar");
        hilo1.start();
        hilo2.start();
    }
}