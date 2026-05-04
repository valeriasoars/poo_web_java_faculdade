package questao3;

public class ContaComTaxa extends ContaBancaria{

    @Override
    public void sacar(double valor){
        super.sacar(valor);
        this.saldo -= 1.00;
    }
}

