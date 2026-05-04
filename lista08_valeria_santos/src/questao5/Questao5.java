package questao5;

import questao4.Diretor;
import questao4.Funcionario;

public class Questao5 {
    void main(){
        Funcionario func = new Diretor(10000.0);

        // func.agendarReuniao(); -> não consegue chamar esse metodo
        /*
        * O compilador decide o que você pode chamar baseado no tipo da variável (a "referência").
        * Como a variável func é do tipo  Funcionario e na classe Funcionario não existe o método agendarReuniao(),
        * o Java bloqueia a chamada por segurança. Ele só enxerga o que está definido no "contrato" do pai.*/

        System.out.println("Resultado: R$ " + func.calcularBonus());

        /*
        * A versão executada é a do Diretor (tipo do objeto).
        * Embora o compilador use o tipo da variável para decidir se você pode chamar o método, a JVM usa o tipo do
        * objeto real na memória para decidir como executar. No momento da execução (Runtime), o Java percebe que aquele
        * Funcionario é, na verdade, um Diretor e usa a regra de bônus mais específica.
        * */

    }

}
