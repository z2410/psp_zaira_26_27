package io.github.some_example_name;

public class Productor implements Runnable {

    private final Almacen almacen;
    private final int tiempo;

    public Productor(Almacen almacen, int tiempo) {
        this.almacen = almacen;
        this.tiempo=tiempo;
    }

    @Override
    public void run() {
        try {

            while(Thread.currentThread().isInterrupted()==false) {
                Thread.sleep(2000);
                almacen.almacenar();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
