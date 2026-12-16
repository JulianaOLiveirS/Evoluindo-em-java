package condicionais;

import java.util.Scanner;

public class DiasSemanaIf {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String continuar = "s";

        while (continuar.equals("s")) {
            System.out.println("Digite um dia da semana(em numeros): ");
            int x = sc.nextInt();
            String dia;

            if (x == 1) {
                dia = "Domingo.";
            } else if (x == 2) {
                dia = "Segunda-feira.";
            } else if (x == 3) {
                dia = "Terca-feira.";
            } else if (x == 4) {
                dia = "Quarta-feira.";
            } else if (x == 5) {
                dia = "Quinta-feira.";
            } else if (x == 6) {
                dia = "Sexta-feira.";
            } else if (x == 7) {
                dia = "Sabado.";
            } else {
                dia = "Valor invalido!";
            }
            System.out.println("Dia da semana: " + dia);

            System.out.println("Deseja consultar outro numero? (s/n): ");
            continuar = sc.next();
        }
        System.out.println("Programa encerrado.");
        sc.close();
    }
}