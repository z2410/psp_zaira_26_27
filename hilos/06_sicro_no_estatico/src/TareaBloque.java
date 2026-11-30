public class TareaBloque {

    //monitor que lo utilizaremos para el bloqueo
    private final Object monitor= new Object();
    private final String nombre;

    public TareaBloque(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void ejecutar() {
        String hilo= Thread.currentThread().getName();
        System.out.printf("%s>>> entra en %s y adquiere el monitor.%n",hilo,this.nombre);
        synchronized (monitor) {
            try {
                for (int paso=1; paso <3;paso++) {
                    System.out.printf("%s>>> se trabaja en %s: paso %d%n",hilo,this.nombre,paso);
                    Thread.sleep(500);
                }
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            finally {
                System.out.printf("%s>>> sale de %s y devuelve el monitor.%n",hilo,this.nombre);
            }
        }
    }
}
