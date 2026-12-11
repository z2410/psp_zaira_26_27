import java.util.concurrent.ThreadLocalRandom;

public class Dado implements Runnable{

    //numero de caras
    private int caras;
    public Dado(int caras) {

        if(caras<1) {
            throw new IllegalArgumentException("el dado debe tener al menos una cara");
        }

        this.caras= caras;
    }

    @Override
    public void run() {
        int resultadoDado= ThreadLocalRandom.current().nextInt(caras)+1;
        System.out.println("resultado del dado: "+resultadoDado);
    }
}
