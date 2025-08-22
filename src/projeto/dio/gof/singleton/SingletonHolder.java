package projeto.dio.gof.singleton;

public class SingletonHolder {

    private static class IntanciaHolder {
        static SingletonHolder instancia = new SingletonHolder();
    }

    private SingletonHolder() {
        super();
    }

    public static SingletonHolder getInstancia() {
        return IntanciaHolder.instancia;
    }
}
