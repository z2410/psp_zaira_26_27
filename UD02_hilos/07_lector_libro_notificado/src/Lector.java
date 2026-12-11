public class Lector implements Runnable{

    Libro libro;

    public Lector(Libro libro) {
        this.libro = libro;
    }

    @Override
    public void run() {

        synchronized (libro) {
            System.out.println("LECTOR>>> "+Thread.currentThread().getName()+" quiere leer el "+libro.titulo);

            try {

                if(!libro.isCompletado()) {
                    libro.wait();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("LECTOR>>> "+Thread.currentThread().getName()+" finaliza la lectura de "+libro.titulo);

        }
    }
}
