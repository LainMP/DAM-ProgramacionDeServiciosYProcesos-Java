
package a2.pkg1_morchon_perez_lain;

import java.util.concurrent.Semaphore;

/**
 * 
 *
 * @author lainm
 */
public class A21_Morchon_Perez_Lain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        /* S1.
        //Se crean 5 filosofos para crear hilos con sus metodos de comer y pensar.
        Filosofos f1 = new Filosofos ("Descartes");
        Filosofos f2 = new Filosofos ("Socrates");
        Filosofos f3 = new Filosofos ("Platon");
        Filosofos f4 = new Filosofos ("Kant");
        Filosofos f5 = new Filosofos ("Hegel");
        */
        
        //para el S2 tenemos que decir los palillos de los que disponen.
        int numPalillos = 5;
        //Hay que crear el array de semaforos, uno por palillo.
        Semaphore [] sem = new Semaphore[numPalillos];
        //Se inicializa el array de semaforos asignando los palillos.
        for (int i = 0; i<numPalillos; i++) {
            sem[i] = new Semaphore(1);//Con el uno indicamos que es un semaforo binario.
        }
        /*
        //creamos los filosofos.
        FilosofosPalillos f1 = new FilosofosPalillos ("Descartes", 0, 1, sem);
        FilosofosPalillos f2 = new FilosofosPalillos ("Socrates", 1, 2, sem);
        FilosofosPalillos f3 = new FilosofosPalillos ("Platon", 2, 3, sem);
        FilosofosPalillos f4 = new FilosofosPalillos ("Kant", 3, 4, sem);
        FilosofosPalillos f5 = new FilosofosPalillos ("Hegel", 4, 0, sem);
        */
        
        /*
        //S3 creamos los filosofos de la clase FilosofosPalillosPantalla.
        FilosofosPalillosPantalla f1 = new FilosofosPalillosPantalla ("Descartes", 0, 1, sem);
        FilosofosPalillosPantalla f2 = new FilosofosPalillosPantalla ("Socrates", 1, 2, sem);
        FilosofosPalillosPantalla f3 = new FilosofosPalillosPantalla ("Platon", 2, 3, sem);
        FilosofosPalillosPantalla f4 = new FilosofosPalillosPantalla ("Kant", 3, 4, sem);
        FilosofosPalillosPantalla f5 = new FilosofosPalillosPantalla ("Hegel", 4, 0, sem);
        */
        
        
        //B. Se crea el BufferMensajes.
        BufferMensajes buffer = new BufferMensajes();
        
        /*
        //B. Instancia de los nuevos filosofos con buffer.
        FilosofosPalillosBuffer f1 = new FilosofosPalillosBuffer (
                "Descartes", 0, 1, sem, buffer
        );
        FilosofosPalillosBuffer f2 = new FilosofosPalillosBuffer (
                "Socrates", 1, 2, sem, buffer
        );
        FilosofosPalillosBuffer f3 = new FilosofosPalillosBuffer (
                "Platon", 2, 3, sem, buffer
        );
        FilosofosPalillosBuffer f4 = new FilosofosPalillosBuffer (
                "Kant", 3, 4, sem, buffer
        );
        FilosofosPalillosBuffer f5 = new FilosofosPalillosBuffer (
                "Hegel", 4, 0, sem, buffer
        );
        */
        
        /*
        //MB1. Instanciacion de filosofos.
        FilosofosPalillosBufferMB1 f1 = new FilosofosPalillosBufferMB1 (
                "Descartes", 0, 1, sem, buffer
        );
        FilosofosPalillosBufferMB1 f2 = new FilosofosPalillosBufferMB1 (
                "Socrates", 1, 2, sem, buffer
        );
        FilosofosPalillosBufferMB1 f3 = new FilosofosPalillosBufferMB1 (
                "Platon", 2, 3, sem, buffer
        );
        FilosofosPalillosBufferMB1 f4 = new FilosofosPalillosBufferMB1 (
                "Kant", 3, 4, sem, buffer
        );
        FilosofosPalillosBufferMB1 f5 = new FilosofosPalillosBufferMB1 (
                "Hegel", 4, 0, sem, buffer
        );
        */
        
        //MB2.
        FilosofosPalillosBufferMB2 f1 = new FilosofosPalillosBufferMB2 (
                "Descartes", 0, 1, sem, buffer
        );
        FilosofosPalillosBufferMB2 f2 = new FilosofosPalillosBufferMB2 (
                "Socrates", 1, 2, sem, buffer
        );
        FilosofosPalillosBufferMB2 f3 = new FilosofosPalillosBufferMB2 (
                "Platon", 2, 3, sem, buffer
        );
        FilosofosPalillosBufferMB2 f4 = new FilosofosPalillosBufferMB2 (
                "Kant", 3, 4, sem, buffer
        );
        FilosofosPalillosBufferMB2 f5 = new FilosofosPalillosBufferMB2 (
                "Hegel", 4, 0, sem, buffer
        );
        
        //El metodo run() de filosofos se ejecuta con start() para que cree los hilos.
        f1.start();
        f2.start();
        f3.start();
        f4.start();
        f5.start();
        
        //B. Espera (join) y Volcado del Buffer.
        // El hilo main debe esperar a que todos los filosofos terminen.
        try {
            // .join() bloquea el hilo main hasta que el ultimo hilo de filosofo muera.
            f1.join();
            f2.join();
            f3.join();
            f4.join();
            f5.join();
            
            buffer.imprimirMensajes();
        
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
        
    }

}
