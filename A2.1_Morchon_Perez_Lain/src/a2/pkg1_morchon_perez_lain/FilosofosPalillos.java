
package a2.pkg1_morchon_perez_lain;

import static java.lang.Thread.sleep;
import java.util.concurrent.Semaphore;

/**
 * S2. Para comer un filósofo requerirá de sus dos palillos. 
 * Si alguno está ocupado, esperará a que se libere. 
 * Para ello se utilizarán semáforos. 
 * Se empleará una nueva clase FilosofoPalillos.
 *-------------------------------------------------------------------------------
 * S4. Como solución al problema de interbloqueo he decidido incluir a un portero
 * en la zona del restaurante que solo permita pasar a 4 filosofos. 
 * Para ello habria que añadir un semaforo estatico
 * para que lo compartan las instancias de filosofo, inicializado en N-1.
 * 
 * @author lainm
 */
public class FilosofosPalillos extends Thread {
    String nombre;
    //El filosofo va a recibir un parametro de tipo array de semaforo.
    Semaphore [] sem;
    //Tambien va a tener un array en el que se va a registrar los palillos que usa.
    int [] palillos = new int[2];
    
    public FilosofosPalillos (String nombre, int palillo1, int palillo2, Semaphore[] sem){
        this.nombre = nombre;
        this.palillos[0] = palillo1;
        this.palillos[1] = palillo2;
        this.sem = sem;
    }
    
    @Override
    public void run(){
        System.out.println("El filosofo : " + this.nombre + " empieza su jornada.");
        for (int i = 0; i < 10; i++){
            comer();
            pensar();        
        }    
        System.out.println("El filosofo : " + this.nombre + " termina su jornada.");
        
    }
    
    public void comer(){
        //Indicamos que el filosofo esta esperando para comer con este mensaje
        System.out.println("El filosofo : " + this.nombre + " esta hambriento.");
        //Con acquire() el filosfo coge los palillos con los que come.
        try {
            sem[palillos[0]].acquire();
            sem[palillos[1]].acquire();
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
        System.out.println("El filosofo : " + this.nombre + " esta comiendo con los palillos " + this.palillos[0] + " y " + this.palillos[1]);
        
        //Ahora indicamos que ha terminado y deja los palillos con release().
        System.out.println("El filosofo : " + this.nombre + " ha comido.");
        sem[palillos[0]].release();
        sem[palillos[1]].release();        
        
        try{
            //El filosofo dedica 2s para comer.
            sleep(2000);
        }catch(InterruptedException ex){
            ex.printStackTrace();
        }
    }
    
    public void pensar(){
        System.out.println("El filosofo : " + this.nombre + " esta pensando");
        try{
            //El filosofo dedica 2s para pensar.
            sleep(6000);
        }catch(InterruptedException ex){
            ex.printStackTrace();
        }
    }

}
