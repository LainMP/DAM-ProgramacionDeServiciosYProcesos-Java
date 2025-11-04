

package a2.pkg1_morchon_perez_lain;


import static java.lang.Thread.sleep;
import java.util.concurrent.Semaphore;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * MB2. Implementa la solucion del interbloqueo propuesta.
 * 
 * @author lainm
 */
public class FilosofosPalillosBufferMB2 extends Thread {
    String nombre;
    long tComiendo, tPensando, tEsperando;
    //El filosofo va a recibir un parametro de tipo array de semaforo.
    Semaphore [] sem;
    //Tambien va a tener un array en el que se va a registrar los palillos que usa.
    int [] palillos = new int[2];
    
    //Referencia al almacen de mensajes compartido.
    private BufferMensajes buffer;
    
    //Atributos MB1.
    private static final int N_FILOSOFOS = 5;
    
    // Contador de filosofos que han terminado su tarea.
    private static int contador = 0;
    
    // Mutex para proteger el contador.
    private static Semaphore mutexContador = new Semaphore(1);
    
    // Semaforo que no va a permitir moverse a los filosofos sin que los demas terminen.
    private static Semaphore barrera = new Semaphore(0);
    
    //MB2. Semaforo estatico para actuar como portero.
    private static Semaphore portero = new Semaphore(N_FILOSOFOS -1, true);
    
    //El constructor ahora recibe BufferMensajes.
    public FilosofosPalillosBufferMB2 (String nombre, int palillo1, int palillo2, Semaphore[] sem, BufferMensajes buffer) {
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
                
                // el filosofo que termina de pensar debe esperar a los demas.
                mutexContador.acquire();
                contador++;
                
                //Se comprueba si es el ultimo en llegar.
                if (contador == N_FILOSOFOS) {
                    //Se resetea el contador
                    contador = 0;
                    
                    //Libera a los 5 filósofos.
                    barrera.release(N_FILOSOFOS);
                }
                
                //Suelta el acceso al contador
                mutexContador.release();
                
                //Bloquea a los 5 filosofos hasta que el 5º ejecute el .release(5)
                barrera.acquire();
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
            
            //Pedir permiso al portero para coger los palillos y comer.
            portero.acquire();
            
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
            
            //Liberar sitio en la mesa para el 5º filosofo que esperaba para comer.
            portero.release();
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