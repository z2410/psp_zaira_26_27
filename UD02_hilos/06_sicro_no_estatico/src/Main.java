//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("caso 1: mismo objeto, un monitor (TAREA)");

        Tarea tareaCompartida= new Tarea("tarea compartida");

        Thread trabajador1= new Thread(new Trabajador("trabajador 1", tareaCompartida));
        Thread trabajador2= new Thread(new Trabajador("trabajador 2", tareaCompartida));

        trabajador1.start();
        trabajador2.start();

        trabajador1.join();
        trabajador2.join();

        System.out.println("caso 2: metodo estatico, MONITOR TAMBIEN COMPARTIDO PERO EN ESTE CASO ES ESTATICO");

        Thread trabajador3= new Thread(new TrabajadorEstatico());
        Thread trabajador4= new Thread(new TrabajadorEstatico());

        trabajador3.start();
        trabajador4.start();

        trabajador3.join();
        trabajador4.join();

    }
}