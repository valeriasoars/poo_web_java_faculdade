package questao1;

public class Impressora {

    // Método 1
    public void imprimir(String texto) {
        System.out.println("Texto: " + texto);
    }

    /* Método 2  ->  método removido
     * a assinatura de um método é definida pelo nome + parâmetros.
     * o tipo de retorno não faz parte da assinatura.
     * como já existe um método = imprimir(String), este causava erro de compilação por duplicidade de assinatura.*/

    /*public int imprimir(String documento) {
        System.out.println("Documento: " + documento);
        return 1;
    }*/

    // Método 3
    public void imprimir(String texto, int copias) {
        System.out.println("Imprimindo " + copias + " cópias de: " + texto);
    }

    // Método 4
    public void imprimir(int copias, String texto) {
        System.out.println("Cópias: " + copias + " do texto: " + texto);
    }

    static void main() {
        Impressora impressora = new Impressora();

        impressora.imprimir("texto modelo");
        impressora.imprimir("modelo relatorio", 10);
        impressora.imprimir(5, "modelo");
    }
}
