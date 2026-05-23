package poo.ex_45_interface;

/**
 *
 * @author Jefferson
 */
public class SmartTV implements DispositivoEletronico{
    
    @Override
    public void ligar(){
        System.out.println("A SmartTV esta ligada.");
    }
    
}
