
package calcularmedia;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * implementa una aplicación que calcula la media aritmética de un conjunto 
 * indeterminado de números que recibe a través de su entrada estándar; 
 * y muestra el resultado como un entero (sin decimales) en su salida estándar. 
 * La aplicación se llamará 'calcularMedia'.
 * 
 * 
 * @author lainm
 */
public class CalcularMedia {

    public static Scanner sc = new Scanner(System.in);
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        ArrayList<Integer> nums = new ArrayList<Integer>();
        
        int suma = 0;
        int media;
        
        //System.out.println("Introduce numeros");
        
        while(sc.hasNextInt()){
            try{
                int numero = sc.nextInt();
                if(numero <0){
                    break;
                }
                nums.add(numero);
                suma += numero;
            }catch(InputMismatchException e){
                break;
            }
        }
        sc.close();
        
        media = suma/nums.size();
        System.out.println("La media es " + media);
        
        
        
        
        
        
    }

}
