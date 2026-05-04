package questao1;

public class CalculadoraDeFrete {

    // R$ 5,00 por quilo
    public double calcularFrete(double peso) {
        return peso * 5.0;
    }

    // R$ 2,00 por quilo + R$ 0,50 por km
    public double calcularFrete(double peso, double distancia) {
        return (peso * 2.0) + (distancia * 0.5);
    }

    // Usa a lógica anterior e adiciona 30% de taxa se for expressa
    public double calcularFrete(double peso, double distancia, boolean ehExpressa) {
        double valorBase = calcularFrete(peso, distancia);
        if (ehExpressa) {
            return valorBase * 1.30;
        }
        return valorBase;
    }

    void main(){
        CalculadoraDeFrete calc = new CalculadoraDeFrete();

        System.out.println("Frete Regional : R$ " + calc.calcularFrete(10.0));
        System.out.println("Frete Longo: R$ " + calc.calcularFrete(10, 100.0));
        System.out.println("Frete Expresso: R$ " + calc.calcularFrete(10, 100, true));
    }
}

/*
 * COMO O COMPILADOR DECIDE
 *
 * 1. Identificação: O compilador busca todos os métodos chamados calcularFrete na classe.
 * 2. Filtragem: Ele descarta os métodos que têm um número de parâmetros diferente dos valores passados.
 * 3. Match de Tipos: O compilador procura a melhor correspondência seguindo esta ordem de prioridade:
 *    - TIPO EXATO: Se passou double, ele busca o método com double.
 *    - PROMOÇÃO PRIMITIVA (Widening): Se passou int e não existe método para int, ele busca long, float ou double.
 *    - AUTOBOXING: Se não houver primitivo compatível, ele tenta transformar em Objeto (ex: int para Integer).
 *
 * Este processo é o "Early Binding" (Ligação Antecipada), pois a decisão é tomada pelo
 * compilador antes do programa ser executado.
 */


/*
 * O que acontece se passar um Integer?
 *
 * Passando um objeto Integer para um parâmetro que espera double, o Java realizará
 * dois processos automáticos: primeiro o "Unboxing", transformando o objeto Integer no
 * primitivo int; em seguida, a "Promoção Primitiva" (Widening), convertendo esse int
 * para double para que ele se encaixe na assinatura do método. O código compilará sem
 * erros porque o Java prioriza manter a compatibilidade numérica antes de desistir
 * da chamada do método.
 */