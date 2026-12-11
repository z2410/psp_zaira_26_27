import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        try {

            String comando="ping localhost";

            ProcessBuilder pb= new ProcessBuilder(comando.split("\\s"));
            Process process= pb.start();
            while(process.isAlive()) {
                System.out.println("el proceso esta vivo");
                System.out.println("id de proceso: "+process.pid()
                        +" linea de comnando: "+process.info().commandLine()
                        +" argumentos del proceso: "+process.info().arguments()
                        +" usuarios: "+process.info().user());
                System.out.println(process.info().command());
                process.waitFor();
                System.out.println(process.waitFor());
                BufferedReader reader= new BufferedReader(new InputStreamReader(process.getInputStream()));
                reader.lines().forEach(System.out::println);
                System.out.println("esta vivo: "+process.isAlive());
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}