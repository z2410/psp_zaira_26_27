//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //crea instancia de contador con 100
        Contador contador= new Contador(100);
        System.out.println("[MAIN] >> valor inicial: "+contador.valor());

        //crea y lanza dos hilos
        Sumador sumador= new Sumador("sumador", contador);
        Restador restador= new Restador("restador", contador);

        Thread hiloRestador= new Thread(restador);

        sumador.start();
        hiloRestador.start();

        //esperar a que ambos hilos terminen antes de continuar
        try {
            sumador.join();
            hiloRestador.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("valor total: "+contador.valor());

    }
}