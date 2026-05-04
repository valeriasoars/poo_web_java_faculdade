package questao2;

public class ContaPoupanca extends Conta{
    @Override
    public void descontarTarifaMensal() {
        this.saldo -= 2.00;
        System.out.println("Conta Poupança: Descontado R$ 2,00. Saldo atual: " + this.saldo);
    }
}
