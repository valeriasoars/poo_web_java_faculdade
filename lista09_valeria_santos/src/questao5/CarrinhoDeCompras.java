package questao5;

public class CarrinhoDeCompras {
    private double total;
    private EstrategiaPagamento estrategia;

    public void adicionarItem(double preco) {
        this.total += preco;
    }

    public void setMetodoPagamento(EstrategiaPagamento estrategia) {
        this.estrategia = estrategia;
    }

    public void finalizarCompra() {
        if (estrategia == null) {
            System.out.println("Erro: Selecione um método de pagamento!");
            return;
        }
        estrategia.processarPagamento(total);
    }


    void main(){
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        carrinho.adicionarItem(150.00);
        carrinho.adicionarItem(50.00);

        carrinho.setMetodoPagamento(new PagamentoPix());
        carrinho.finalizarCompra();

        carrinho.setMetodoPagamento(new PagamentoCartao());
        carrinho.finalizarCompra();
    }
}

/*
* A implementação baseada no padrão Strategy é superior pois respeita o Princípio do Aberto/Fechado (OCP):
* o sistema está aberto para extensões, mas fechado para modificações. Na abordagem antiga com if/else, cada
* vez que um novo método de pagamento surgia, era necessário abrir e alterar a classe principal, o que gerava
* riscos de quebrar regras de negócio já testadas e criava um código inflado e difícil de manter.
* Com o Strategy e o polimorfismo, a lógica de cada pagamento é isolada em sua própria classe; assim, para adicionar
* Criptomoedas ou qualquer outro método futuro, basta criar uma nova implementação da interface sem tocar em uma única
* linha do código do CarrinhoDeCompras.
* */