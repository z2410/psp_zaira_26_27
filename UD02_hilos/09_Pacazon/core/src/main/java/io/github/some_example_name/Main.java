package io.github.some_example_name;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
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
    private final List<Sprite> paquetes = new ArrayList<>();

    // Gravedad del paquete
    private static final float GRAVEDAD = -250f; // Píxeles por segundo

    // Barra de paquetes
    private final Texture[] almacenImagenes = new Texture[6];
    private Sprite almacenSprite;

    //produccoin y logistica y almacenaje
    Almacen almacen;
    private Thread hiloProductor;
    private Thread hiloLogistica;
    private final Queue<Boolean> avisoPaquetes= new ConcurrentLinkedQueue<>();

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

        // Codigo a borrar
        // Probamos a lanzar un paquete
        // crearPaquete();

        // PRODUCTOR-CONSUMIDOR
        almacen= new Almacen();
        hiloProductor= new Thread(new Productor(almacen), "productor");
        hiloLogistica= new Thread(new Logistica(almacen, avisoPaquetes), "logistica");

        //arrancamos los hilos
        hiloProductor.start();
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

            // Si el paquete toca suelo lo eliminamos
            if (paquete.getY() < 0f) {
                iterador.remove();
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
