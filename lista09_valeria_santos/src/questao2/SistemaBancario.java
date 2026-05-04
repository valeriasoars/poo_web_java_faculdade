package questao2;

public class SistemaBancario {
    void main(){
        Conta minhaConta = new ContaCorrente();
        minhaConta.descontarTarifaMensal();

    }
}

/*
* Por que o Java executa o método da ContaCorrente?
*
* na sobrescrita, o comportamento é determinado pelo tipo do objeto real (o que foi criado com new) e
* não pelo tipo da variável (a referência).
*
*
* O papel da JVM
*
* o papel da JVM é realizar a Ligação Tardia (Late Binding):
* 1. Identificação em Runtime: Ao chegar na linha minhaConta.descontarTarifaMensal(), a JVM não olha para o código
* escrito, mas sim para o endereço de memória da variável.
* 2. Busca na Tabela de Métodos: A JVM verifica: "Este objeto na memória é de qual classe?". Ao identificar que é
* uma ContaCorrente, ela busca a implementação do método descontarTarifaMensal dentro dessa classe específica.
* 3.Execução: Se a classe filha sobrescreveu o método, a JVM ignora a versão da classe pai e executa a versão da filha.
* */