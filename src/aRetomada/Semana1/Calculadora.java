package aRetomada.Semana1;


public class Calculadora {
    public static void main(String[] args) {
        System.out.println(Calculadora.multiplicacao(10,5));
        System.out.println(Calculadora.soma(10,5));
        System.out.println(Calculadora.divisao(10,5));
        System.out.println(Calculadora.porcentagem(10,5));
        System.out.println(Calculadora.subtracao(10,5));

    }

    private static double soma(double n1 , double n2){
        double resultado;
        resultado = n1 + n2;
        return resultado;
    }
    private static double multiplicacao(double n1 , double n2){
        return n1 * n2;
    }
    private static double divisao(double n1 , double n2){
        if( n2 == 0){
            throw new IllegalArgumentException("Não é possível dividir por 0.");
        }
        return n1 / n2;
    }
    private static double subtracao(double n1 , double n2){

        return n1 - n2;
    }
    private static double porcentagem(double n1 , double n2){
        return (n1 * n2) / 100;
    }
}
