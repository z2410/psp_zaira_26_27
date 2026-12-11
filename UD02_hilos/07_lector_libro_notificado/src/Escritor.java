public class Escritor implements Runnable{

    Libro libro;

    public Escritor(Libro libro) {
        this.libro=libro;
    }

    @Override
    public void run() {
        synchronized (libro) {
            System.out.println("ESCRITOR>>> comienza a escribir "+libro.titulo);

            try {

                Thread.sleep(1000);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            libro.setCompletado(true);

            System.out.println("ESCRITOR>>> ha acabado el libro");

            //notificamos al siguiente
            //esto es un error
            //libro.notify();
            libro.notifyAll();
            System.out.println("ESCRITOR>>> ha avisado a 1 lector");

        }
    }
}
