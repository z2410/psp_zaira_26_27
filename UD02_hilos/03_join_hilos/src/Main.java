//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //grupo impar
        ThreadGroup impar = new ThreadGroup("grupo impar");

        //grupo par
        ThreadGroup par= new ThreadGroup("grupo par");

        //generamos hilos como si no hubiera un mañana
        Thread localThread1= null;

        for (int i = 0; i < 100; i++) {

            if(i%2 ==0) {
                localThread1= new Thread(par, new ejemploHilo(), "Hilo par ", i);
            }
            else {
                localThread1= new Thread(impar, new ejemploHilo(), "Hilo impar ", i);
            }
            if(i==7) {
                impar.interrupt();
            }

            localThread1.setPriority(i+1);
            localThread1.start();

            try {
                localThread1.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

    }
}