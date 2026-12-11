public class ClaseCompartida {
    //Valores que vamos a utilizar P-C
    int valorAccedido;
    private int tamanyoAlmacen;

    ClaseCompartida() {
        this.valorAccedido = 0;
        tamanyoAlmacen = 5;
    }

    //Accion de producir un elemento
    public synchronized void producirUnElemento(){
        if(valorAccedido>tamanyoAlmacen){
            try {
                System.out.println("Almacen lleno ...");
                wait();
            } catch (InterruptedException e){
                //Tratamos las excepciones
            }
        }
        //Si que podemos producir
        valorAccedido++;
        System.out.println("HEmos producido un nuevo elemento.");
        notifyAll();
    }

    //Accion de consumir un elemento
    public synchronized void consumirUnElemento(){
        if(tamanyoAlmacen==0){
            try {
                System.out.println("No hay elementos ...");
                wait();
            } catch (InterruptedException e){
                //Tratamos las excepciones
            }
        }
        //Si que podemos producir
        valorAccedido--;
        System.out.println("Hemos consumido un nuevo elemento.");
        notifyAll();
    }
}
