
package lanzadorprocesos;

import java.io.File;

/**
 *
 * @author lainm
 */
public class LanzadorProcesos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String jarFile = "C:\\Users\\lainm\\Documents\\NetBeansProjects\\escritorProtegido\\dist\\escritorProtegido.jar";
        File fichero = new File(jarFile);
        String rutaJar = fichero.getAbsolutePath();
        
        String ficheroResultado = "C:\\Users\\lainm\\Documents\\NetBeansProjects\\lanzadorProcesos\\escritorLanzadorMB.txt";
        Process proceso;
        
        try{
            for(int i=1; i<=10; i++){
                proceso = Runtime.getRuntime().exec("java -jar " + rutaJar + " " + ficheroResultado + " " + (i*10));
            }
        }catch(SecurityException ex){
            System.out.println("Ha ocurrido un error de seguridad.");
            System.out.println("No se ha podido crear el proceso por falta de permisos.");
        }catch(Exception ex){
            System.out.println("Ha ocurrido un error, descripcion: " + ex.toString());
        }
        
    }

}
