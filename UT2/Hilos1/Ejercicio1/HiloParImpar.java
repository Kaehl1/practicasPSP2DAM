package practicasPSP2DAM.UT2.Hilos1.Ejercicio1;

class HiloParImpar implements Runnable {
    private int tipo;
    public HiloParImpar(int tipo) {
        this.tipo = tipo;
    }

    @Override 
    public void run() {
        switch (tipo){
            case 1:
                for (int i = 1; i <= 100; i++) {
                    if(i%2 == 0){
                        System.out.println("Hilo "+Thread.currentThread().getName() + ": " + i);
                    }
                }
                break;
            case 2:
                for(int i = 101; i<=200; i++){
                    if(i%2 != 0){
                        System.out.println("Hilo "+Thread.currentThread().getName() + ": " + i);
                    }
                }
                break;
        }
    }
}
