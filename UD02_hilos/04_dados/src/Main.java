//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Thread [] dados= new Thread[10];

        // crear y lanzar los hilos de los dados
        for (int i = 0; i < dados.length; i++) {
            Dado dado= new Dado(6);
            dados[i]= new Thread(dado);
            dados[i].start();
        }

        try {
            for (Thread dado: dados) {
                dado.join();
            }

            System.out.println("todos los dados han terminado de lanzar.");

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}