package condicionais;
import java.util.Scanner;

public class TrocoCentavos {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        
        int centavos = sc.nextInt();

        int reais = centavos / 100;
        int sobra = centavos % 100;

        System.out.println(reais + " reais e " + sobra + " centavos");

        sc.close();
    }
}
