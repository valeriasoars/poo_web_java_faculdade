package questao3;

public class SistemaBancario {
    void main(){
        ContaComTaxa contaComTaxa = new ContaComTaxa();
        contaComTaxa.sacar(10.0);
    }
}


/*
 * INÍCIO: A execução parte do método main().
 *
 * NÍVEL 1 main():
 *   - A JVM cria o primeiro quadro (frame) da pilha.
 *   - Chama contaComTaxa.sacar(10.0) e fica aguardando.
 *
 * NÍVEL 2 ContaComTaxa.sacar(10.0):
 *   - Entra no método da subclasse.
 *   - Ao ler 'super.sacar(valor)', este quadro é "pausado".
 *   - O controle "pula" para a classe ancestral (Pai).
 *
 * NÍVEL 3 - TOPO ContaBancaria.sacar(10.0):
 *   - O controle chega à classe pai.
 *   - Executa a lógica original: (saldo = saldo - valor).
 *   - FIM DO MÉTODO: Este quadro é REMOVIDO da pilha.
 *
 * RETORNO AO NÍVEL 2 ContaComTaxa.sacar:
 *   - O controle retoma exatamente na linha após o 'super'.
 *   - Executa a taxa: (saldo = saldo - 1.00).
 *   - FIM DO MÉTODO: Este quadro é REMOVIDO da pilha.
 *
 * RETORNO AO NÍVEL 1 main():
 *   - O controle volta ao main.
 *   - Como não há mais instruções, a pilha é esvaziada e o programa encerra.
 * */
