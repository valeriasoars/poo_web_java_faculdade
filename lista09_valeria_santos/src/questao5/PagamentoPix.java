package questao5;

public class PagamentoPix implements EstrategiaPagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Gerando QR Code para pagamento via PIX no valor de R$ " + valor);
    }
}
