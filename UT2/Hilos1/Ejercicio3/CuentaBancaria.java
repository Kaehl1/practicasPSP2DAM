package practicasPSP2DAM.UT2.Hilos1.Ejercicio3;

// Clase CuentaBancaria
// Definición de la cuenta con un saldo inicial y de las operaciones para
//ingresar dinero (método ingresarDinero) y sacar dinero (método sacarDinero) de la cuenta

public class CuentaBancaria {
    //Saldo inicial de la cuenta
    int saldo = 1000;
    
    //método sacarDinero:
    // nombre -> persona que realiza la operación
    //importe -> cantidad a retirar
    synchronized void sacarDinero (String nombre, int importe)
    {
        if(getSaldo() >= importe){
            restar(importe);
            System.out.println(nombre + " ha retirado " + importe + ". Saldo actual: " + getSaldo());
        }
        else{
            System.out.println(nombre + " no puede retirar " + importe + ". Saldo insuficiente: " + getSaldo());
        }
        //Después de la operación dormir el hilo
        try {
            Thread.sleep(1000);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    //método ingresarDinero
    //nombre -> persona que realiza la operación
    //importe -> cantidad a retirar
    synchronized void ingresarDinero (String nombre, int importe)
    {
        sumar(importe);
        System.out.println(nombre + " ha ingresado " + importe + ". Saldo actual: " + getSaldo());
        
        //Después de la operación dormir el hilo
        try {
            Thread.sleep(1000);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public int getSaldo() {
        return saldo;
    }

    private void restar(int cantidad) {
        saldo = saldo - cantidad;
    }

    private void sumar(int cantidad) {
        saldo = saldo + cantidad;
    }
}
