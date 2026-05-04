package questao2;

public class Processador {
    public void processar(double numero) {
        System.out.println("Processando um double: " + numero);
    }

    public void processar(Integer numero) {
        System.out.println("Processando um Integer (Wrapper): " + numero);
    }


    void main() {
        int valor = 10;

        Processador processar = new Processador();
        processar.processar(valor); // → chama processar(double)

    /*
     1. Prioridade de Widening: No Java, a promoção primitiva (Widening) tem precedência
     sobre o Autoboxing. O compilador prioriza transformar um int em doubl
     antes de tentar transformá-lo em um objeto Integer.

     2. Desempenho: A promoção para double é uma operação de baixo nível na CPU,
     enquanto o Autoboxing exige a criação de um objeto na memória Heap,
     o que é computacionalmente mais caro.

     3. Compatibilidade: Como um int cabe perfeitamente em um double sem perda
     de precisão, o Java entende que esta é a conversão mais segura e eficiente.

     4. Hierarquia: Se exisstisse um método processar(int)  esse seria a primeira escolha.
     Como ele não existe, o Java segue para a promoção primitiva (double)
     e só usaria o Integer como último recurso
     */
    }
}
