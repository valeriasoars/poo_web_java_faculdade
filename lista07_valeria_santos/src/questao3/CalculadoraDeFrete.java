package questao3;

public class CalculadoraDeFrete {
    private double frete = 2.5;

    public double calcular(double distancia) {
        return distancia * frete;
    }

    public double calcular(double distancia, double peso) {
        return (distancia * frete) + (peso * 1);
    }

    public double calcular(double distancia, boolean clienteVip) {
        if (clienteVip) {
            return 0.0;
        } else {
            return calcular(distancia);
        }
    }

    void main(){
        CalculadoraDeFrete frete = new CalculadoraDeFrete();

        System.out.println("Frete 1: " + frete.calcular(10));
        System.out.println("Frete 2: " + frete.calcular(10, 30));
        System.out.println("Frete VIP: " + frete.calcular(10, true));
        System.out.println("Frete normal(frete 1): " + frete.calcular(10, false));
    }
}
