import java.util.Random;

public class Vendedor implements Runnable{

    private static int envio;

    public static int consulta() {
        Random r= new Random();

        envio= r.nextInt(1,7);

        return envio;
    }

    @Override
    public void run() {

    }
}
