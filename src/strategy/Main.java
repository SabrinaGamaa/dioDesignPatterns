package strategy;

public class Main {
    public static void main(String[] args) {

        System.out.println("----------- Strategy -----------");

        Comportamento normal = new ComportamentoNormal();
        Comportamento defensivo = new ComportamentoDefensivo();
        Comportamento agressivo = new ComportamentoAgressivo();

        Robo robo = new Robo();

        robo.setStrategy(normal);
        System.out.println(robo);
        robo.mover();

        robo.setStrategy(agressivo);
        robo.mover();

        robo.setStrategy(defensivo);
        robo.mover();

    }
}
