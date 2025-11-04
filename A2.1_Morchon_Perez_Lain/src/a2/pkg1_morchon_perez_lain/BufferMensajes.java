
package a2.pkg1_morchon_perez_lain;

import java.util.LinkedList;
import java.util.Queue;

/**
 * B.BufferMensajes
 * Clase que actúa como almacén FIFO para los mensajes de los filosofos.
 * 
 * 
 * @author lainm
 */
public class BufferMensajes {

    // Se usa una LinkedList como una implementación de la interfaz Queue.
    // Garantiza el comoportamiento FIFO.
    private Queue<String> colaDeMensajes;
    
    public BufferMensajes () {
        //inicializa la cola
        this.colaDeMensajes = new LinkedList<>();
    }
    
    /**
     * Añade un mensaje a la cola.
     * metodo synchronized de exclusion mutua. Solo un hilo de filosofo puede ejecutar este metodo a la vez.
     * *@param mensaje El texto a almacenar.
     */
    public synchronized void agregarMensaje(String mensaje) {
        this.colaDeMensajes.add(mensaje);
    }
    
    /**
     * Imprime y vacia los mensajes de la cola, en orden FIFO.
     * 
     */
    public void imprimirMensajes() {
        System.out.println("Inicio del volcado de mensajes.");
        
        //Mientras la cola no este vacia.
        while (!this.colaDeMensajes.isEmpty()) {
            //.poll() recupera y elimina el elemento de la cabeza de la cola.
            System.out.println(this.colaDeMensajes.poll());
        }
        
        System.out.println("Fin del volcado de mensajes.");
    }
}
