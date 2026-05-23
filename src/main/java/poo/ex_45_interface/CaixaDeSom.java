package poo.ex_45_interface;

/**
 *
 * @author Jefferson
 */
public class CaixaDeSom implements DispositivoEletronico{
    @Override
    public void ligar(){
        System.out.println("A Caixa de som esta ligada");
    }
}
