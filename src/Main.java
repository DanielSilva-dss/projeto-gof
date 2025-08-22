import projeto.dio.gof.facade.Facade;
import projeto.dio.gof.singleton.Singleton;
import projeto.dio.gof.singleton.SingletonHolder;
import projeto.dio.gof.singleton.SingletonPlus;
import projeto.dio.gof.strategy.*;


public class Main {
    public static void main(String[] args) {

        // Singleton

        Singleton padrao = Singleton.getInstancia();
        System.out.println(padrao);
        padrao = Singleton.getInstancia();
        System.out.println(padrao);

        SingletonPlus maisRapido = SingletonPlus.getInstancia();
        System.out.println(maisRapido);
        maisRapido = SingletonPlus.getInstancia();
        System.out.println(maisRapido);

        SingletonHolder aindaMaisRapido = SingletonHolder.getInstancia();
        System.out.println(aindaMaisRapido);
        aindaMaisRapido = SingletonHolder.getInstancia();
        System.out.println(aindaMaisRapido);

        // Strategy

        Comportamento normal = new ComportamentoNormal();
        Comportamento defensivo = new ComportamentoDefensivo();
        Comportamento agressivo = new ComportamentoAgressivo();

        Robo robo = new Robo();
        robo.setComportamento(normal);
        robo.mover();
        robo.mover();
        robo.setComportamento(defensivo);
        robo.mover();
        robo.setComportamento(agressivo);
        robo.mover();
        robo.mover();
        robo.mover();

        // Facade

        Facade facade = new Facade();
        facade.migrarCliente("Daniel", "20339-280");

    }

}