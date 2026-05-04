package questao1;

public class RelogioDigital extends Relogio{

    /*@Override
    public String formatarhoras(int hora, int minuto) {
        return String.format("%02d:%02d", hora, minuto);
    }

     O compilador gera um erro de compilação: Method does not override method from its superclass

     a anotação @Override é um contrato e voce ta garantido que esse método existe na classe pai. como o nome
     está diferente, o compilador nao encontra esse metodo da classe pai e trava o codigo
    */


   public String formatarHora(int hora, int minuto) {
        return String.format("%02d:%02d", hora, minuto);
    }

    /*
    * o codigo compila
    * @Override não é obrigatoria para que aconteça a sobrescrita. se a assinatura(o nome, o parametro e o retorno)
    *  for comparativel
    * o java fara a sobrescrita.
    * */


    /*public void formatarHora(int hora, int minuto) {
        System.out.println(hora + ":" + minuto);
    }*/

    /*
    * o codigo não compila
    *
    * Quebra do Contrato de Sobrescrita: Ao estender uma classe, a subclasse assume um "contrato". Se a classe pai
    * (Relogio) prometeu que o método formatarHora() devolve uma String, a subclasse (RelogioDigital) é obrigada
    *  a devolver String ou um subtipo dela.
    *
    * Incompatibilidade de void com String: Como o retorno mudou para 'void', o Java bloqueia a compilação. Para o
    * compilador, isso não é uma sobrescrita válida e nem uma sobrecarga permitida (pois a sobrecarga exige parâmetros
    * diferentes, não apenas retornos diferentes).
    *
    *  O caso da String: Como a classe String é 'final' no Java, ela não possui subclasses. Portanto, não existe
    * "retorno covariante" para String; o retorno na classe filha deve ser EXATAMENTE igual (String).
    *
    *  ******
    *
    * RETORNO COVARIANTE:  o retorno da classe pai deve ser uma classe que permita herança (não pode ser final)
    * e o retorno da classe filha deve ser uma subclasse (um "filho") dela.
    *
    * EXEMPLO1 SE O PAI PEDISSE UM OBJECT PODERIA USAR INTEGER OU STRING JA QUE SAO DO TIPO OBJECT
    *
    * EXEMPLO 2 UMA CLASSE CACHORRO QUE É UM TIPO DE ANIMAL
    * class Abrigo { public Animal adotar() { return new Animal();}
    * class AbrigoDeCaes extends Abrigo { @Override public Cachorro adotar() { // todo Cachorro ainda é um Animal.
    * return new Cachorro(); }
    *
    * */
}
