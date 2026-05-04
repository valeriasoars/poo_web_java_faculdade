package questao4;

public class Matematica {

    public void somar(int a, double b) {
        System.out.println("Chamou: int, double");
    }

    public void somar(double a, int b) {
        System.out.println("Chamou: double, int");
    }

    void main(){
        Matematica matematica = new Matematica();
       // matematica.somar(10,20);

        /* vai dar erro de compilação pq não existe um método somar(int, int)
        o Java tenta converter automaticamente os valores para chamar:somar(int, double) ou somar(double, int)
        so as duas opções são igualmente válidas e ai ocorre ambiguidade na chamada do método.*/
    }
}
