package questao4;

public class SistemaEmpresa {
    void main(){
        Funcionario comum = new Funcionario(2000);
        Gerente gerente = new Gerente(5000);
        Diretor diretor = new Diretor(10000);

        imprimirBonus(comum);
        imprimirBonus(gerente);
        imprimirBonus(diretor);
    }

    public static void imprimirBonus(Funcionario f) {
        System.out.println("O bônus deste funcionário é: R$ " + f.calcularBonus());
    }
}
