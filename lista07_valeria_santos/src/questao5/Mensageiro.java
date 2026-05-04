package questao5;

public class Mensageiro {

    public void enviar(Object obj) {
        System.out.println("Enviando um Objeto");
    }

    public void enviar(String str) {
        System.out.println("Enviando uma String");
    }

    void main(){
        Mensageiro mensageiro = new Mensageiro();
        mensageiro.enviar(null);

        // O método enviar(String) é chamado, pois String é mais específico que Object.
        // O Java sempre escolhe o método mais específico na hierarquia.
    }
}
