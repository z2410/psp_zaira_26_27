public class Trabajador implements Runnable{

    private final Tarea tarea;
    private final String nombre;

    public Trabajador(String nombre,Tarea tarea) {
        this.nombre=nombre;
        this.tarea = tarea;
    }

    @Override
    public void run() {
        System.out.println(this.nombre+" >>> comienza a trabajar e intenta ejecutar la tarea "+tarea.getNombre());
    }
}
