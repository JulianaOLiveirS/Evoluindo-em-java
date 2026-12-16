package condicionais;
import java.util.Scanner;

public class PositivosNegativos {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero(positivo ou negativo): ");
        int N = sc.nextInt();

        if(N < 0){
            System.out.println("NEGATIVO");
        } else{
            System.out.println("POSITIVO");
        }
        sc.close();
    }

}
