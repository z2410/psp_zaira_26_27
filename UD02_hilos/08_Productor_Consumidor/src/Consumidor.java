public class Consumidor extends Thread{
    private ClaseCompartida objetoCompartido;

    Consumidor(ClaseCompartida objetoCompartido)
    {
        this.objetoCompartido = objetoCompartido;
    }

    @Override
    public void run(){
        try{
            //Produciremos un elemento
            objetoCompartido.consumirUnElemento();
            //Esperamos de forma artificial producir un nuevo elemento
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            //Tratamos las excepciones
        }
    }
}
