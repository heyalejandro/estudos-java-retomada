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
            double nota = scanner.nextDouble();
            if(nota < 0){
                System.out.println("Não é possível ter uma nota menor que zero.");
                scanner.close();
                return;
            }
            notas[i] = nota;
        }

       imprimeNotas(notas);
        scanner.close();
    } catch (RuntimeException e) {
            System.out.println("Apenas números");
            scanner.next();
        }

    }

       //separando métodos independentes


    private static double maiorNota(double [] maiorNota){
        double notaMaior = maiorNota[0];
     for(double p: maiorNota){
         if(p > notaMaior){
             notaMaior = p;
         }
     }
        return notaMaior;
    }

    private static double menorNota(double [] menorNota){
        double notaMenor = menorNota[0];
        for(double p:menorNota){
            if(p < notaMenor){
                notaMenor = p;
            }
        }
        return notaMenor;
    }
    private static double mediaDasNotas(double [] mediaNotas){
        double somarNota = 0;
        for(double p: mediaNotas){
            somarNota += p;
            }
        somarNota = somarNota/mediaNotas.length;
        return somarNota;
        }
        private static void imprimeNotas(double [] notas){
            System.out.println("Sua maior nota: " + maiorNota(notas));
            System.out.println("Sua menor nota: " + menorNota(notas));
            System.out.println("Sua média simples: " + mediaDasNotas(notas));        }
    }



