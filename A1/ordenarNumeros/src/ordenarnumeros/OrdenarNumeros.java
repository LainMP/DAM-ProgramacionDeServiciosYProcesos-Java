
package ordenarnumeros;


import java.util.ArrayList;
import java.util.Collections;
import java.util.InputMismatchException;
import java.util.Scanner;


/**
 * Ejercicio S2: Implementa una aplicación que ordena un conjunto indeterminado 
 * de números que recibe a través de su entrada estándar; y muestra el resultado 
 * de la ordenación en su salida estándar. La aplicación se llamará 'ordenarNumeros'.
 * 
 *
 * @author lainm
 */



public class OrdenarNumeros {

    /**
     *  Implementa una aplicación que ordena un conjunto indeterminado de números
     * que recibe a través de su entrada estándar; y muestra el resultado de la 
     * ordenación en su salida estándar. La aplicación se llamará 'ordenarNumeros'.
     * 
     * @param args the command line arguments
     */
    
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        ArrayList<Integer> nums = new ArrayList<Integer>();
        
        /*
        //Ejercicio planteado para que funcione la entrada de numeros al ArrayList y los imprima ordenados.
        System.out.println("Introduce numeros");
        
        while(true){
            try{
                int numero = sc.nextInt();
                if(numero <0){
                    break;
                }
                nums.add(numero);
            }catch(InputMismatchException e){
                break;
            }
        }
        
        Collections.sort(nums);
        
        System.out.println("Numeros ordenados");
        for(int numero : nums){
            System.out.println(numero);
        }
        */
        
        
        
       //Ejercicio para que se concatene con el de Aleatorios
       
       while(sc.hasNextInt()){
           nums.add(sc.nextInt());
       }
       sc.close();
       
       Collections.sort(nums);
       
        //System.out.println("Numeros ordenados");
       
       for(int numero : nums){
           System.out.println(numero);
       }
        
    }

}
