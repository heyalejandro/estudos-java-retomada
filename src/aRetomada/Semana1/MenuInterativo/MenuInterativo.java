package aRetomada.Semana1.MenuInterativo;

import java.util.Locale;
import java.util.Scanner;

public class MenuInterativo {
    static void main() {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.ENGLISH);


        int opcao = 0;

            do {
                System.out.println("1-Cadastrar");
                System.out.println("2-Listar");
                System.out.println("3-Sair");
                try {

                    opcao = scanner.nextInt();
                    if (opcao < 1 || opcao > 3) {
                        System.out.println("Insira um numero válido");
                    }
                    switch (opcao) {
                        case 1:
                            System.out.println("Usuario cadastrado!");
                            break;
                        case 2:
                            System.out.println("Usuario listado");
                            break;
                        case 3:
                            System.out.println("Usuario Saiu");
                            break;
                    }
                } catch (RuntimeException e) {
                    System.out.println("Apenas números");
                    scanner.next();
                }
            }while (opcao != 3) ;
    }
}
