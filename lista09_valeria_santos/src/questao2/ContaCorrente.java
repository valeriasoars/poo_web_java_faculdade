package questao2;

public class ContaCorrente extends  Conta{
    @Override
    public void descontarTarifaMensal() {
        this.saldo -= 15.00;
        System.out.println("Conta Corrente: Descontado R$ 15,00. Saldo atual: " + this.saldo);
    }
}
