

package a2.pkg1_morchon_perez_lain;


import static java.lang.Thread.sleep;
import java.util.concurrent.Semaphore;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * B. Clase que ya no imprime directamente en pantalla.
 * Guarda todos sus mensajes de estado en un objeto BufferMensajes compartido que se le pasa en el constructor.
 * 
 * @author lainm
 */
public class FilosofosPalillosBuffer extends Thread {
    String nombre;
    long tComiendo, tPensando, tEsperando;
    //El filosofo va a recibir un parametro de tipo array de semaforo.
    Semaphore [] sem;
    //Tambien va a tener un array en el que se va a registrar los palillos que usa.
    int [] palillos = new int[2];
    
    //NUEVO ATRIBUTO
    //Referencia al almacen de mensajes compartido.
    private BufferMensajes buffer;
    
    //El constructor ahora recibe BufferMensajes.
    public FilosofosPalillosBuffer (String nombre, int palillo1, int palillo2, Semaphore[] sem, BufferMensajes buffer) {
        this.nombre = nombre;
        this.palillos[0] = palillo1;
        this.palillos[1] = palillo2;
        this.sem = sem;
        this.buffer = buffer;
    }
    
    @Override
    public void run() {
        try {
            //Ahora se guarda el mensaje en el buffer. 
            
            buffer.agregarMensaje("El filosofo : " + this.nombre + " empieza su jornada.");
            
            
            for (int i = 0; i < 10; i++){
                comer();
                pensar();        
            }            
            
            terminarJornada();
            
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }
    
    public void comer () throws InterruptedException {
        long tIni = System.currentTimeMillis();
        //Se propaga la interruptedException en lugar de poner try catch.            
            buffer.agregarMensaje("El filosofo " + this.nombre + " esta hambriento.");           
            
            //El filosofo coge los palillos.
            sem[palillos[0]].acquire();
            sem[palillos[1]].acquire();            
            tEsperando += System.currentTimeMillis() - tIni;
            
            tIni = System.currentTimeMillis();
            buffer.agregarMensaje("El filosofo " + this.nombre + " esta comiendo con los palillos " 
                    + this.palillos[0] + " y " + this.palillos[1]);
                        
            //El filosofo tarda 2s en comer
            sleep(2000); 
            
            buffer.agregarMensaje("El filosofo " + this.nombre + " ha comido.");
            
            tComiendo += System.currentTimeMillis() - tIni;
            
            //Libera los palillos.
            sem[palillos[0]].release();
            sem[palillos[1]].release();       
    }
    
    public void pensar() throws InterruptedException {
            long tIni = System.currentTimeMillis();
        
            buffer.agregarMensaje("El filosofo : " + this.nombre + " esta pensando");            
            //El filosofo dedica 2s para pensar.
            sleep(6000);  
            tPensando += System.currentTimeMillis() - tIni;
    }
    
    public void terminarJornada(){
        /* Se necesita hacer este bloque synchronized para poner el candado y
         * hasta que no se termina el bloque no se libera.
         */
        synchronized (this.buffer) {
            buffer.agregarMensaje("------------------------------------------------------------------");        
            buffer.agregarMensaje("El filosofo " + this.nombre + " termina su jornada "  );
            buffer.agregarMensaje(" Tiempo comiendo -  " + (double)tComiendo/1000 + "s");
            buffer.agregarMensaje(" Tiempo esperando - " + (double)tEsperando/1000 + "s");
            buffer.agregarMensaje(" Tiempo pensando - " + (double)tPensando/1000 + "s");
            buffer.agregarMensaje("------------------------------------------------------------------");
        }    
    }

}