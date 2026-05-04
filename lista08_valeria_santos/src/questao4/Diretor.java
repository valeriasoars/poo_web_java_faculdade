package questao4;

public class Diretor extends Gerente{

    public Diretor(double salario) {
        super(salario);
    }

    @Override
    public double calcularBonus() {
        return super.calcularBonus() + 1000.00;
    }

    public void agendarReuniao(){}
}
