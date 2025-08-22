package projeto.dio.gof.singleton;

public class SingletonPlus {

    private static SingletonPlus instancia = new SingletonPlus();

    private SingletonPlus() {
        super();
    }

    public static SingletonPlus getInstancia() {
        return instancia;
    }
}
