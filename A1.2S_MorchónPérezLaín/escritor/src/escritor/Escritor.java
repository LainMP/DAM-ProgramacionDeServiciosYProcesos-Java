
package escritor;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author lainm
 */
public class Escritor {

    /**
     * Crea una aplicación llamada escritor que escriba en un fichero llamado 
     * escritor.txt, aquello que se le pase como parámetro de entrada, 
     * 100 veces en líneas diferentes. Entre una escritura y otra habrá un tiempo
     * de 100 milisegundos. Las operaciones de escritura se realizarán sin control 
     * de concurrencia. 
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String ruta = args[0];
        
        try(BufferedWriter bf = new BufferedWriter(new FileWriter(ruta))){
            for(int i = 0; i<1000; i++){
                bf.write(args[1] + System.lineSeparator());
                bf.flush();
                try{
                    Thread.sleep(10);
                }catch(InterruptedException e){
                    System.out.println(e.getMessage());
                }
                
            }
        }catch(IOException e){
            
            System.out.println("No se ha podido crear el fichero. - " + e.getMessage());
        }
        
        
    }

}
