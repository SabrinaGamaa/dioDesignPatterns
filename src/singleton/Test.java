package singleton;

public class Test {

    public static void main(String[] args) {

        System.out.println("Testes Relacionados ao Design Sigleton: ");
        SingletonLazy lazy = SingletonLazy.getInstance();
        System.out.println(lazy);

        lazy = SingletonLazy.getInstance();
        System.out.println(lazy);


        System.out.println();
        
        SingletonEager eager = SingletonEager.getInstance();
        System.out.println(eager);


        System.out.println();

        SingletonLazyHolder lazyHolder = SingletonLazyHolder.getInstance();
        System.out.println(lazyHolder);
    }
}
