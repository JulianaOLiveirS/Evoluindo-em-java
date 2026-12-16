package condicionais;

import java.util.Scanner;

public class DiasSemanasSwitch {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String continuar = "s";

        do {
            System.out.println("Digite um dia da semana (em numeros): ");
            int x = sc.nextInt();
            String dia;

            switch (x) {
                case 1:
                    dia = "Domingo";
                    break;
                case 2:
                    dia = "Segunda-feira";
                    break;
                case 3:
                    dia = "Terca-feira";
                    break;
                case 4:
                    dia = "Quarta-feira";
                    break;
                case 5:
                    dia = "Quinta-feira";
                    break;
                case 6:
                    dia = "Sexta-feira";
                    break;
                case 7:
                    dia = "Sabado";
                    break;
                default:
                    dia = "Valor invalido!";
            }

            System.out.println("Dia da semana: " + dia);
            System.out.println("Deseja consultar outro (s/n): ");
            continuar = sc.next();
            
        } while (continuar.equalsIgnoreCase("s"));
        System.out.println("Programa encerrado.");
        sc.close();
    }
}
