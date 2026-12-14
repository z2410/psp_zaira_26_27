package io.github.some_example_name;

import java.util.Queue;

public class Logistica implements Runnable {

    private final Almacen almacen;
    private final Queue<Boolean> avisoPaqutes;
    private final Queue<Boolean> avisoPaqutesAm;

    public Logistica(Almacen almacen, Queue<Boolean> avisoPaqutes, Queue<Boolean> avisoPaqutesAm) {
        this.almacen = almacen;
        this.avisoPaqutes = avisoPaqutes;
        this.avisoPaqutesAm= avisoPaqutesAm;
    }

    @Override
    public void run() {
        try {

            while(Thread.currentThread().isInterrupted()==false) {
                Thread.sleep(2000);
                almacen.servir();
                //avisar a juego que hay un paquete
                avisoPaqutes.offer(Boolean.TRUE);
                avisoPaqutesAm.offer(Boolean.TRUE);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
