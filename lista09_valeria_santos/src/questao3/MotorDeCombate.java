package questao3;

import java.util.List;

public class MotorDeCombate {
    public void iniciarTurno(List<Personagem> personagens) {
        for (Personagem p : personagens) {
            p.atacar();
        }
    }
}


/*
* Quantas linhas de código precisarão ser alteradas no MotorDeCombate para adicionar o "Assassino"?
*
* Nenhuma. A classe MotorDeCombate permanecerá exatamente como está. Só precisará criar a nova classe Assassino extends
* Personagem e instanciá-la em algum lugar do jogo.
*
*
* Como o polimorfismo protege o código cliente (o motor)?
* O polimorfismo protege o motor através do Desacoplamento. O MotorDeCombate não depende de classes específicas
* (Mago, Guerreiro), mas sim de uma abstração (Personagem).
* "Todo Personagem sabe atacar". Ele não precisa saber como cada um ataca.
*
* */