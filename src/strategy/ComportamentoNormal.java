package strategy;

public class ComportamentoNormal implements Comportamento {

    @Override
    public void mover() {
        System.out.println("Robô: Estou me movendo agora!");
    }
}
