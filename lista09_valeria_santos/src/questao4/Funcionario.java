package questao4;

public class Funcionario {
    protected double salario;

    public Funcionario(double salario) {
        this.salario = salario;
    }

    public double calcularBonus() {
        return this.salario * 0.10;
    }
}
