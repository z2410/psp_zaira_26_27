//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Libro libro= new Libro("1984");

        Lector paco= new Lector(libro);
        Lector noelia= new Lector(libro);

        //guardamos los hilos
        Thread pacoHilo= new Thread(paco, "Paco");
        Thread noeliaHilo= new Thread(noelia, "noelia");

        pacoHilo.start();
        noeliaHilo.start();

        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        //el escritor empieza a escribir
        Escritor escritor= new Escritor(libro);
        Thread escritorHilor= new Thread(escritor);
        escritorHilor.start();

        Lector juanito= new Lector(libro);

        //guardamos los hilos
        Thread juanitoilo= new Thread(juanito, "juanito");

    }
}