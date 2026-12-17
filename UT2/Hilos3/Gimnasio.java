package practicasPSP2DAM.UT2.Hilos3;

public class Gimnasio {
    public static void main(String[] args) {
        Puerta puerta = new Puerta();
        Cola cola = new Cola(puerta);
        Cliente[] clientes = new Cliente[20];
        for (int i = 0; i < 20; i++) {
            clientes[i] = new Cliente(cola, i + 1);
            clientes[i].start();
        }
        for (int i = 0; i < 20; i++) {
            try {
                clientes[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
