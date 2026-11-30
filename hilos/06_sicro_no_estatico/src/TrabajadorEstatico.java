public class TrabajadorEstatico implements Runnable{
    @Override
    public void run() {
        System.out.println(" >>> comienza a trabajar e intenta ejecutar la tarea estatica "+Thread.currentThread().getName());
        TareaEstatica.ejecutar();
    }
}
