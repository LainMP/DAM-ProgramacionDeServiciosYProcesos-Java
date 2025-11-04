
package a2.pkg1_morchon_perez_lain;


import java.util.concurrent.Semaphore;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * S3. Se asegurará la exclusión mutua (sólo un hilo podrá acceder simultáneamente) 
 * en las operaciones de escritura por pantalla, para prevenir que 
 * la información a mostrar de los filósofos se mezcle. 
 * Para ello se utilizarán semáforos. Se empleará una nueva clase FilosofoPalillosPantalla. 
 *---------------------------------------------------------------------------------
 * S4. Como solución al problema de interbloqueo he decidido incluir a un portero
 * en la zona del restaurante que solo permita pasar a 4 filosofos. 
 * Para ello habria que añadir un semaforo estatico
 * para que lo compartan las instancias de filosofo, inicializado en N-1.
 * @author lainm
 */
public class FilosofosPalillosPantalla extends Thread {
    String nombre;
    long tComiendo, tPensando, tEsperando;
    //El filosofo va a recibir un parametro de tipo array de semaforo.
    Semaphore [] sem;
    //Tambien va a tener un array en el que se va a registrar los palillos que usa.
    int [] palillos = new int[2];
    
    //Para el S3 vamos a crear un semaforo estatico para los metodos que escriben en pantalla.
    static Semaphore escribir = new Semaphore (1, true);
    
    public FilosofosPalillosPantalla (String nombre, int palillo1, int palillo2, Semaphore[] sem) {
        this.nombre = nombre;
        this.palillos[0] = palillo1;
        this.palillos[1] = palillo2;
        this.sem = sem;
    }
    
    @Override
    public void run() {
        try {
            //Protegemos el mensaje de comienzo 
            escribir.acquire();
            System.out.println("El filosofo : " + this.nombre + " empieza su jornada.");
            escribir.release();
            
            for (int i = 0; i < 10; i++){
                comer();
                pensar();        
            }    
            
            //Protegemos el mensaje de fin
            escribir.acquire();
            terminarJornada();
            escribir.release();
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }
    
    public void comer () {
        try {
            long tIni = System.currentTimeMillis();
            //Protegemos la escritura de -Está hambriento-
            escribir.acquire();
            System.out.println("El filosofo " + this.nombre + " esta hambriento.");
            escribir.release();
            
            //El filosofo coge los palillos.
            sem[palillos[0]].acquire();
            sem[palillos[1]].acquire();
            tEsperando += System.currentTimeMillis() - tIni;
            
            tIni = System.currentTimeMillis();
            //Protegemos el -Está comiendo-
            escribir.acquire();
            System.out.println("El filosofo " + this.nombre + " esta comiendo con los palillos " 
                    + this.palillos[0] + " y " + this.palillos[1]);
            escribir.release();
            
            //El filosofo tarda 2s en comer
            sleep(2000);
            
            //Protegemos el mensaje de -Ha comido-
            escribir.acquire();
            System.out.println("El filosofo " + this.nombre + " ha comido.");
            tComiendo += System.currentTimeMillis() - tIni;
            
            escribir.release();
            
            //Libera los palillos.
            sem[palillos[0]].release();
            sem[palillos[1]].release();
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }
    
    public void pensar() {
        try {
            long tIni = System.currentTimeMillis();
            //Protegemos el mensaje de esta pensando
            escribir.acquire();
            System.out.println("El filosofo : " + this.nombre + " esta pensando");
            escribir.release();
            
            //El filosofo dedica 2s para pensar.
            sleep(6000);
            tPensando += System.currentTimeMillis() - tIni;
        } catch(InterruptedException ex) {
            ex.printStackTrace();
        }
    }
    
    public void terminarJornada(){
        System.out.println("------------------------------------------------------------------");        
        System.out.println("El filosofo " + this.nombre + " termina su jornada "  );
        System.out.println(" Tiempo comiendo -  " + (double)tComiendo/1000 + "s");
        System.out.println(" Tiempo esperando - " + (double)tEsperando/1000 + "s");
        System.out.println(" Tiempo pensando - " + (double)tPensando/1000 + "s");
        System.out.println("------------------------------------------------------------------");
    }

}
