import java.util.concurrent.ThreadLocalRandom;

public class Sumador extends Thread{

    private Contador contador;

    public Sumador(String nombre, Contador contador) {
        super(nombre);
        this.contador=contador;
    }

    @Override
    public void run() {
        //incrementa el contador 300 veces esperando entre 50 y 150ms
        for (int i = 0; i < 500; i++) {
            contador.incrementar();

            try {
                System.out.println("[SUMANDO] >> valor actual: "+contador.valor());

                Thread.sleep(ThreadLocalRandom.current().nextInt(10, 150));

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }

}
