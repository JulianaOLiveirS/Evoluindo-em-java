package condicionais;
import java.util.Scanner;

public class ImparPar {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite um numero para verificar se é par ou ímpar: ");
        int num = sc.nextInt();

        if(num % 2 == 0){
            System.out.println("Par!");
        }else {
            System.out.println("Impar!");
        }

        sc.close(); 
    }
}
