package practicasPSP2DAM.UT2.Hilos3;

public class Cola {
    private Puerta puerta;
    private int aforoMaximo = 5;
    private int aforoActual = 0;

    public Cola(Puerta puerta) {
        this.puerta = puerta;
    }

    public boolean comprobarAforo(){
        if(aforoActual < aforoMaximo){
            puerta.setAbierta(true);
            return true;
        }
        puerta.setAbierta(false);
        return false;
    }

    public synchronized boolean entrar(int idCliente) {
        boolean puertaAbierta = comprobarAforo();
        while ((puertaAbierta = comprobarAforo()) == false) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        aforoActual++;
        notifyAll();
        System.out.println("El cliente " + idCliente + " ha entrado al gimnasio.");
        return puertaAbierta;
    }

    public synchronized void salir(int idCliente) {
        aforoActual--;
        notifyAll();
        System.out.println("El cliente " + idCliente + " ha salido del gimnasio.");
    }
}
