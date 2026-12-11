import java.util.concurrent.ThreadLocalRandom;

public class Restador implements Runnable {

    private Contador contador;
    private String nombre;

    public Restador(String nombre,Contador contador) {
        this.nombre=nombre;
        this.contador=contador;
    }

    @Override
    public void run() {
        for (int i = 0; i < 500; i++) {
            contador.decrementa();

            try {
                System.out.println("[RESTANDO] >> valor actual: "+contador.valor());

                Thread.sleep(ThreadLocalRandom.current().nextInt(10, 150));

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

    }
}
