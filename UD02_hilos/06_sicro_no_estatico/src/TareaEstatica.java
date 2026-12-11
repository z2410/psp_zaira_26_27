public class TareaEstatica {

    public static synchronized void ejecutar() {
        String hilo= Thread.currentThread().getName();
        System.out.printf("%s>>> entra y adquiere el monitor de la tarea ESTATICA.%n",hilo);
        try {
            for (int paso=1; paso <3;paso++) {
                System.out.printf("%s>>> se trabaja en %s: paso %n",hilo,paso);
                Thread.sleep(500);
            }
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        finally {
            System.out.printf("%s>>> sale de y devuelve el monitor.%n",hilo);
        }

    }
}
