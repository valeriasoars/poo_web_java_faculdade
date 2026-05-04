package questao4;

public class Diretor extends Funcionario {
    public Diretor(double salario) {
        super(salario);
    }

    @Override
    public double calcularBonus() {
        double bonusPadrao = super.calcularBonus();
        return bonusPadrao + 5000.00;
    }
}


/*
Copiar e colar a fórmula cria duplicidade de código e gera um alto risco de inconsistência, pois qualquer alteração
futura na regra de bônus exigiria atualizações manuais em múltiplos lugares; se uma classe for esquecida, o sistema
apresentará cálculos errados. Além disso, essa prática ignora o reaproveitamento de lógica, aumentando as chances de
erros de digitação e dificultando a manutenção, enquanto o uso do super.calcularBonus()
garante que o Diretor herde automaticamente qualquer atualização feita na classe pai,
mantendo a integridade dos dados na memória.
* */