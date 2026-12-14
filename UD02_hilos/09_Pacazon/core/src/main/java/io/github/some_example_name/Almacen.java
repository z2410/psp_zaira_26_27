package io.github.some_example_name;

public class Almacen {
    //los tiempos randoms no se como hacerlos
    private static final int MAX_PAQUETES = 5;
    private int paquetesAlmacenados;

    public synchronized void almacenar() throws InterruptedException {
        //Control de produccion

        while(paquetesAlmacenados>=MAX_PAQUETES) {
            wait();
        }
        paquetesAlmacenados++;
        System.out.println("Paquete almacenado.");
        notifyAll();
    }

    public synchronized void servir() throws InterruptedException {
        //Control de logistica
        while(paquetesAlmacenados==0) {
            wait();
        }
        paquetesAlmacenados--;
        System.out.println("Paquete servido.");
        notifyAll();
    }

    public synchronized int getPaquetesAlmacenados(){ return paquetesAlmacenados;}
}
