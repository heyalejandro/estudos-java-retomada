package aRetomada.Semana1.SistemaDeNotas;

import java.util.Locale;
import java.util.Scanner;

public class operadoresLogicos {
    static void main() {
        try {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.ENGLISH);
        System.out.println("Digite sua nota: ");
        double nota = scanner.nextDouble();

        //verificar se a nota está entre 0 e 10
            if(nota < 0 || nota > 10 ){
                System.out.println("ERRO: digite um número entre 0 e 10");
               return;
            }

        //classificando notas por else if
         if(nota >= 9 ){
             System.out.println("Excelente");
            }
           else if(nota >= 7 ){
                System.out.println("Bom");
            }
           else if(nota >= 5 ){
                System.out.println("Aprovado");
            }
           else{
                System.out.println("Reprovado");
            }

            //com switch
            int faixa = (int) nota;
            switch (faixa){
                case 9 : case 10:
                    System.out.println("Excelente");break;
                case 7 : case 8:
                    System.out.println("Bom");break;
                case 6 : case 5:
                    System.out.println("Aprovado");break;
                default:
                    System.out.println("Reprovado");break;
            }
         } catch (RuntimeException e) {
            System.out.println("Entrada inválida. Digite um número.");
         }

    }
}
