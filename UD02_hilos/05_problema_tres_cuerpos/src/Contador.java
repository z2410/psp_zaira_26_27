public class Contador {
    private int cuenta;

    public Contador(int cuenta) {
        this.cuenta = cuenta;
    }

    public void incrementar() {
        this.cuenta++;
    }
    public void decrementa() {
        this.cuenta--;
    }
    public int valor() {
        return this.cuenta;
    }
}
