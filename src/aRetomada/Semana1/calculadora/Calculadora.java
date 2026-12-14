package aRetomada.Semana1.calculadora;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.ENGLISH);

        try {
            System.out.print("Digite o primeiro número: ");
            double n1 = scanner.nextDouble();
            System.out.print("Digite o segundo número: ");
            double n2 = scanner.nextDouble();

            System.out.println("Soma: " + Calculadora.soma(n1, n2));
            System.out.println("Subtração: " + Calculadora.subtracao(n1, n2));
            System.out.println("Multiplicação: " + Calculadora.multiplicacao(n1, n2));
            System.out.println("Divisão: " + Calculadora.divisao(n1, n2));
            System.out.println("Porcentagem: " + Calculadora.porcentagem(n1, n2));
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Digite um número.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        scanner.close();
    }

    private static double soma(double n1, double n2) {
        return n1 + n2;
    }

    private static double multiplicacao(double n1, double n2) {
        return n1 * n2;
    }

    private static double divisao(double n1, double n2) {
        if (n2 == 0) {
            throw new IllegalArgumentException("Não é possível dividir por 0.");
        }
        return n1 / n2;
    }

    private static double subtracao(double n1, double n2) {
        return n1 - n2;
    }

    private static double porcentagem(double n1, double n2) {
        return (n1 * n2) / 100;
    }
}