package aRetomada.Semana1.SistemaDeNotasComArray;

import java.util.Locale;
import java.util.Scanner;

public class SistemaDeNotasComArray {
    static void main() {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.ENGLISH);

        try{System.out.println("Quantas notas deseja consultar?");
        int quantidade = scanner.nextInt();

       if(quantidade <= 0 ){
           System.out.println("Escreva uma quantidade maior do que zero.");
           scanner.close();
           return;
       }

       double [] notas = new double[quantidade];

        for (int i = 0; i < quantidade; i++) {
            System.out.println("Digite a nota: " + (i + 1) );
            notas[i] = scanner.nextDouble();
        }

       metodoNotas(notas);
        scanner.close();
    } catch (RuntimeException e) {
            System.out.println("Apenas números");
            scanner.next();
        }}




    private static void metodoNotas(double [] notasDoUsuario){
        double maiorNota = notasDoUsuario[0];
        double menorNota = notasDoUsuario[0];
        double somarNota = 0;

        for(double p: notasDoUsuario){
            if(p > maiorNota){
                maiorNota = p;
            }
        }

        for(double p: notasDoUsuario){
            if(p < menorNota){
                menorNota = p;
            }
        }

        for(double a:notasDoUsuario){
            somarNota += a;
        }
        double mediaTotal = somarNota/notasDoUsuario.length;

        System.out.println("A sua maior nota foi : " + maiorNota);
        System.out.println("A sua menor nota: " + menorNota);
        System.out.println("A media total das notas é de: " + mediaTotal);
       }
    }


