package poo.ex_45_interface;

/**
 *
 * @author Jefferson
 */
public class Ex_45_ControleRemoto {

    public static void main(String[] args) {
        
        LampadaInteligente n1 = new LampadaInteligente();
        SmartTV n2 = new SmartTV();
        CaixaDeSom n3 = new CaixaDeSom();
        
        n1.ligar();
        n2.ligar();
        n3.ligar();
        
    }
}
