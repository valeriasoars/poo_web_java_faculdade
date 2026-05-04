package questao3;

public class ContaBancaria {
    protected double saldo  = 200;
    public void sacar(double valor){
        this.saldo -= valor;
    }
}
