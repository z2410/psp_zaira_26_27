
public class Main {
    void main() {
        //Crea el obejto compartido
        ClaseCompartida objetoCompartido = new ClaseCompartida();

        //Productor y Consumidor
        Productor productor = new Productor(objetoCompartido);
        Consumidor consumidor = new Consumidor(objetoCompartido);
    }
}
