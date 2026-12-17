package practicasPSP2DAM.UT2.Hilos1.Ejercicio2;

public class HiloSumasRestas implements Runnable {
    private static int numero=1000;
    private int numveces;
    private String operacion;
    
    //Constructor de la clase
    public HiloSumasRestas (int numveces, String operacion){
        this.numveces = numveces;
        this.operacion = operacion;
    }
    
    //Incrementará numero el numvece indicado
    public int incrementar (int numveces){
        for (int i = 0; i < numveces; i++) {
            numero++;
        }
        return numero;
    }
    
    //Decrementará numero el numvece indicado
    public int decrementar (int numveces){
        for (int i = 0; i < numveces; i++) {
            numero--;
        }
        return numero;
    }
    
    public void run() {
        //Si la operación es “+” se invocará al método incrementar
        if (operacion.equals("+")) {
            int num = incrementar(numveces);
            System.out.println("Hilo "+Thread.currentThread().getName() + ": " + num);
        }

        //Si la operación es “-” se invocará al método decrementar
        if (operacion.equals("-")) {
            int num = decrementar(numveces);
            System.out.println("Hilo "+Thread.currentThread().getName() + ": " + num);
        }
    }
}