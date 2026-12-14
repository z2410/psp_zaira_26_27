public class Cliente implements Runnable {

    private final Vendedor vendedor;

    public Cliente(Vendedor vendedor) {
        this.vendedor = vendedor;
    }


    @Override
    public void run() {

        System.out.println("inicia el cliente");
        vendedor.consulta();

    }
}
