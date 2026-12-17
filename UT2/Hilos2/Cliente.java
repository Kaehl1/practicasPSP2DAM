package practicasPSP2DAM.UT2.Hilos2;

public class Cliente extends Thread {
    private Cola cola;
    private int idCliente;

    public Cliente(Cola cola, int idCliente) {
        this.cola = cola;
        this.idCliente = idCliente;
    }

    public void run() {
        int numCaja = cola.entrarEnCaja(idCliente);
        try {
        Thread.sleep((long) (Math.random() * 10000));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        cola.salirDeCaja(idCliente, numCaja);
    }
}
