package questao4;

public class Gerente extends Funcionario {
    public Gerente(double salario) {
        super(salario);
    }

    @Override
    public double calcularBonus() {
        return this.salario * 0.20;
    }


}
