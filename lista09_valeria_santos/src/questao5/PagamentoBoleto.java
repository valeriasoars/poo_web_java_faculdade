package questao5;

public class PagamentoBoleto implements EstrategiaPagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Boleto bancário de R$ " + valor + " enviado para o e-mail.");
    }
}
