package practicasPSP2DAM.UT2.Hilos2;

public class Cola {
    private Caja[] cajas;

    public Cola(int numCajas) {
        cajas = new Caja[numCajas];
        for (int i = 0; i < numCajas; i++) {
            cajas[i] = new Caja();
        }
    }

    public int buscarCajaLibre() {
        for (int i = 0; i < cajas.length; i++) {
            if (!cajas[i].isOcupada()) {
                return i;
            }
        }
        return -1; // No hay cajas libres
    }

    public synchronized int entrarEnCaja(int idCliente){
        int cajaLibre = buscarCajaLibre();

        while((cajaLibre = buscarCajaLibre()) == -1){
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        cajas[cajaLibre].setOcupada(true);
        System.out.println("Caja " + cajaLibre + " atendiendo al cliente " + idCliente);
        return cajaLibre;
    }

    public synchronized void salirDeCaja(int idCliente, int cajaId){
        cajas[cajaId].setOcupada(false);
        System.out.println("Caja " + cajaId + " termino con el cliente " + idCliente);
        notifyAll();
    }
}
