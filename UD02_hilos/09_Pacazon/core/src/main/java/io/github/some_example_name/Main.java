package io.github.some_example_name;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    // Clases para manejar el sprite camioneta
    private float velocidadCamioneta = 400f;
    private Texture camionetaImgD;
    private Texture camionetaImgI;
    private Sprite camionetaSprite;

    // Paquete
    private Texture paqueteImg;
    private Texture paqueteAmImg;
    private final List<Sprite> paquetes = new ArrayList<>();

    // Gravedad del paquete
    private static final float GRAVEDAD = -250f; // Píxeles por segundo

    // Barra de paquetes
    private final Texture[] almacenImagenes = new Texture[6];
    private Sprite almacenSprite;

    //Vida
    private final Texture[] vidaImagen = new Texture[4];
    private Sprite vidaSprite;
    private int vida=3;

    //produccoin y logistica y almacenaje
    Almacen almacen;
    private Thread hiloProductor;
    private Thread hiloLogistica;
    private Thread hiloProductorAm;
    private final Queue<Boolean> avisoPaquetes= new ConcurrentLinkedQueue<>();
    private final Queue<Boolean> avisoPaquetesAm= new ConcurrentLinkedQueue<>();

    @Override
    public void create() {
        // Controlador de las imagenes
        batch = new SpriteBatch();
        // SPRITES
        // CAMIONETA
        camionetaImgD = new Texture("camionetaD.png");
        camionetaSprite = new Sprite(camionetaImgD);
        camionetaImgI = new Texture("camionetaI.png");

        // Cambiar tamaño y posicion de la camioneta
        camionetaSprite.setSize(128,128);
        camionetaSprite.setPosition(10,10);

        // PAQUETE
        paqueteImg = new Texture("paquete.png");
        paqueteAmImg = new Texture("paqueteAm.png");

        // BARRA DE PAQUETES
        // Cargamos una sola vez las imágenes de los estados de 0 a 5.
        for (int i = 0; i < almacenImagenes.length; i++) {
            almacenImagenes[i] = new Texture(
                "animaciones/estadoalmacen/almacen-" + i + ".png"
            );
        }
        almacenSprite = new Sprite(almacenImagenes[0]);
        almacenSprite.setSize(
            160f,
            160f * almacenImagenes[0].getHeight() / almacenImagenes[0].getWidth()
        );

        //vida
        for (int i = 0; i < vidaImagen.length; i++) {
            vidaImagen[i] = new Texture(
                "estadovida/vida-" + i + ".png"
            );
        }
        vidaSprite = new Sprite(vidaImagen[vida]);
        vidaSprite.setSize(
            100f,
            100f * vidaImagen[vida].getHeight() / vidaImagen[vida].getWidth()
        );
        vidaSprite.setPosition(10, 550);

        // Codigo a borrar
        // Probamos a lanzar un paquete
        // crearPaquete();

        // PRODUCTOR-CONSUMIDOR
        Random r= new Random();
        int tiempoAm= r.nextInt(200);
        int tiempo= r.nextInt(300);
        almacen= new Almacen();
        hiloProductor= new Thread(new Productor(almacen,tiempo), "productor");
        hiloProductorAm= new Thread(new Productor(almacen,tiempoAm), "productor amarillo");
        hiloLogistica= new Thread(new Logistica(almacen, avisoPaquetes,avisoPaquetesAm), "logistica");

        //arrancamos los hilos
        hiloProductor.start();
        hiloProductorAm.start();
        hiloLogistica.start();

    }

    @Override
    public void render() {
        //Pinta el color del fondo
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        //cuando logistica avisa de paquete lo lanza
        while (avisoPaquetes.poll()!= null) {
            crearPaquete();
        }
        while (avisoPaquetesAm.poll()!= null) {
            crearPaqueteAm();
        }

        //Velocidad de la camioneta
        float delta = Gdx.graphics.getDeltaTime();
        float desplazamiento = velocidadCamioneta * delta;

        //Capturamos evento de teclas
        //Modificamos la imagen dependiendo de la dirección
        if(Gdx.input.isKeyPressed(Input.Keys.RIGHT))
        {
            //Calculamos los límites de la pantalla para que la camioneta no se salga
            if(camionetaSprite.getX()+camionetaSprite.getWidth()+desplazamiento<Gdx.graphics.getWidth()){
                camionetaSprite.setRegion(camionetaImgD);
                camionetaSprite.translateX(desplazamiento);
            }
        }
        if(Gdx.input.isKeyPressed(Input.Keys.LEFT))
        {
            if(camionetaSprite.getX()-desplazamiento>0){
                camionetaSprite.setRegion(camionetaImgI);
                camionetaSprite.translateX(-desplazamiento);
            }
        }

        // LANZAMOS TODOS LOS PAQUETES QUE TENGAMOS ALMACENADOS EN EL ARRAY de paquetes
        Iterator<Sprite> iterador = paquetes.iterator();
        while (iterador.hasNext()) {
            // Tratamos uno a uno todos los paquetes
            Sprite paquete = iterador.next();
            paquete.translateY(GRAVEDAD*delta);

            if(vida<=0) {
                hiloProductor.interrupt();
                hiloLogistica.interrupt();
                dispose();

            }

            // Si el paquete toca suelo lo eliminamos y quitamos vida
            if (paquete.getY() < 0f) {
                iterador.remove();
                vida= vida-1;
                vidaSprite = new Sprite(vidaImagen[vida]);
                vidaSprite.setSize(
                    100f,
                    100f * vidaImagen[vida].getHeight() / vidaImagen[vida].getWidth()
                );
                vidaSprite.setPosition(10, 550);
            }
            // Si el paquete toca la camioneta lo eliminamos
            if (camionetaSprite.getBoundingRectangle()
                .overlaps(paquete.getBoundingRectangle())) {
                iterador.remove();

            }
        }



        //REPINTA EN CADA FRAME
        batch.begin();
        almacenSprite.draw(batch);
        vidaSprite.draw(batch);
        camionetaSprite.draw(batch);
        for(Sprite paquete:paquetes){
            paquete.draw(batch);
        }
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        camionetaImgD.dispose();
        camionetaImgI.dispose();
        paqueteImg.dispose();
        for (Texture imagen : almacenImagenes) {
            imagen.dispose();
        }
    }

    public void crearPaqueteAm(){
        Sprite paquete = new Sprite(paqueteAmImg);
        paquete.setSize(48, 48);
        float limiteX = Math.max(0f, Gdx.graphics.getWidth() - paquete.getWidth());
        paquete.setPosition(
            MathUtils.random(limiteX),
            Math.max(0f, Gdx.graphics.getHeight() - paquete.getHeight())
        );
        paquetes.add(paquete);
    }

    public void crearPaquete(){
        Sprite paquete = new Sprite(paqueteImg);
        paquete.setSize(48, 48);
        float limiteX = Math.max(0f, Gdx.graphics.getWidth() - paquete.getWidth());
        paquete.setPosition(
            MathUtils.random(limiteX),
            Math.max(0f, Gdx.graphics.getHeight() - paquete.getHeight())
        );
        paquetes.add(paquete);
    }
}
