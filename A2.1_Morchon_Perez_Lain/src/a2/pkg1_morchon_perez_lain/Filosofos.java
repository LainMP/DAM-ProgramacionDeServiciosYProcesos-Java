
package a2.pkg1_morchon_perez_lain;





/**
 * S1. No habrá impedimentos para que un filósofo pueda pensar o comer. 
 * El tiempo simulado de cada una de estas acciones se implementará con una 
 * instrucción sleep, con p.e. 6 segundos para pensar y 2 segundos para comer. 
 * Se empleará una clase Principal y otra Filosofo.
 * 
 * @author lainm
 */
public class Filosofos extends Thread {
    String nombre;
    long tComiendo, tPensando, tEsperando;
    
    public Filosofos (String nombre){
        this.nombre = nombre;
    }
    
    @Override
    public void run(){
        System.out.println("El filosofo : " + this.nombre + " empieza su jornada.");
        for (int i = 0; i < 10; i++){
            comer();
            pensar();  
        }    
        terminarJornada();        
    }
    
    public void comer() {
        long tIni = System.currentTimeMillis();
        System.out.println("El filosofo : " + this.nombre + " esta comiendo.");
        try{
            //El filosofo dedica 2s para comer.
            sleep(2000);
        }catch(InterruptedException ex){
            ex.printStackTrace();
        }
        tComiendo += System.currentTimeMillis() - tIni;
    }
    
    public void pensar(){
        long tIni = System.currentTimeMillis();
        System.out.println("El filosofo : " + this.nombre + " esta pensando");
        try{
            //El filosofo dedica 2s para pensar.
            sleep(6000);
        }catch(InterruptedException ex){
            ex.printStackTrace();
        }
        tPensando += System.currentTimeMillis() - tIni;
    }
    
    public void terminarJornada(){
        System.out.println("------------------------------------------------------------------");        
        System.out.println("El filosofo " + this.nombre + " termina su jornada "  );
        System.out.println(" Tiempo comiendo -  " + (double)tComiendo/1000 + "s");
        System.out.println(" Tiempo pensando - " + (double)tPensando/1000 + "s");
        System.out.println("------------------------------------------------------------------");
    }

}
