
package escritorprotegido;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/**
 *
 * @author lainm
 */
public class EscritorProtegido {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        File fichero;
        RandomAccessFile raf;
        FileLock bloqueo;
        
        String data ;
        
        
        
        try{
            fichero = new File(args[0]);
            
            raf = new RandomAccessFile(fichero, "rwd");
            
            for(int i = 0; i<1000; i++){
                data = args[1];
                
                Thread.sleep(10);
                
                bloqueo = raf.getChannel().lock();
                
                raf.seek(raf.length());
                
                raf.writeChars(data + "\n");
                
                bloqueo.release();
                bloqueo = null;
            }
            System.out.println("Escritura en el fichero terminada");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        
    }

}
