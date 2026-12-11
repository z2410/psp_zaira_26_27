public class ejemploHilo implements Runnable{
    @Override
    public void run() {

        String ThreadName= Thread.currentThread().getName();
        System.out.println("["+ThreadName+"] : Iniciando.");
        System.out.println("["+ThreadName+"] : Prioridad: "+Thread.currentThread().getPriority());
        System.out.println("["+ThreadName+"] : id : "+ Thread.currentThread().getId());
        System.out.println("["+ThreadName+"] : Grupo : " +Thread.currentThread().getThreadGroup().getName());
        System.out.println("["+ThreadName+"] : Estado : "+ Thread.currentThread().getState());

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
