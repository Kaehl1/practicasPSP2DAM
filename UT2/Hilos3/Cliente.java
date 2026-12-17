package practicasPSP2DAM.UT2.Hilos3;

public class Cliente extends Thread{
    private Cola cola;
    private int idCliente;

    public Cliente(Cola cola, int idCliente) {
        this.cola = cola;
        this.idCliente = idCliente;
    }

    public void run(){
        cola.entrar(idCliente);
        try {
            Thread.sleep((long) (Math.random() * 10000));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        cola.salir(idCliente);
    }
    
}
