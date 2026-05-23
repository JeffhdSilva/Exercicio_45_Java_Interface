package poo.ex_45_interface;

/**
 *
 * @author Jefferson
 */
public class LampadaInteligente implements DispositivoEletronico{
    
    @Override
    public void ligar(){
        System.out.println("A Lampada Inteligente esta ligada.");
    }
    
}
