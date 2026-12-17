package practicasPSP2DAM.UT2.Hilos1.Ejercicio2;

public class HiloSumasRestasEjecutar {
    public static void main(String[] args) {
        Thread hilo1 = new Thread(new HiloSumasRestas(100, "+"), "HiloSuma1");
        Thread hilo2 = new Thread(new HiloSumasRestas(200, "-"), "HiloResta2");
        Thread hilo3 = new Thread(new HiloSumasRestas(1, "+"), "HiloSuma3");
        Thread hilo4 = new Thread(new HiloSumasRestas(1, "-"), "HiloResta4");
        
        hilo1.start();
        try{
            hilo1.join();
        }catch(Exception e){System.out.println(e);}
        
        hilo3.start();
        try{
            hilo3.join();
        }catch(Exception e){System.out.println(e);}
        
        hilo4.start();
        try{
            hilo4.join();
        }catch(Exception e){System.out.println(e);}
        
        hilo2.start();
        try{
            hilo2.join();
        }catch(Exception e){System.out.println(e);}
    }
}
