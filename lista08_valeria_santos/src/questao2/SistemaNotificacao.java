package questao2;

import java.util.Scanner;

public class SistemaNotificacao {
    void main(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escolha o tipo de envio: 1 para SMS, 2 para Email");
        int escolha = scanner.nextInt();
        Notificacao n;

        if (escolha == 1) {
            n = new SMS();
        } else if (escolha == 2) {
            n = new Email();
        } else {
            n = new Notificacao();
        }

        n.enviar();

        scanner.close();


        /*
        * Por que o compilador não consegue saber qual mensagem será impressa antes de você digitar o número no teclado?
        *
        * O compilador não consegue prever o resultado porque ele valida apenas o tipo da variável
        * (a referência Notificacao), garantindo que o método existe. A decisão real de qual mensagem será
        * impressa é adiada para o tempo de execução, pois o objeto concreto (SMS ou Email)
        * só é criado na memória após a escolha do usuário no teclado. Assim, é a JVM quem identifica o objeto real
        * no momento da chamada e executa a versão correta do método.
        * */
    }

}
