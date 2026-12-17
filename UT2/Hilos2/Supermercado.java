package practicasPSP2DAM.UT2.Hilos2;

public class Supermercado {
    public static void main(String[] args){
        Cola cola = new Cola(3);
        Cliente[] clientes = new Cliente[15];
        for (int i = 0; i < 15; i++) {
            clientes[i] = new Cliente(cola, i + 1);
            clientes[i].start();
        }
        for (int i = 0; i < 15; i++) {
            try {
                clientes[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Supermercado cerrado.");
    }
}
