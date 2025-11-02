import java.util.Locale;
import java.util.Scanner;


public class EX6 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
           /*
           Ler um número inteiro N e calcular todos os seus divisores.
           */

        System.out.println("Digite um número inteiro");
        int userEntrance = sc.nextInt();

        for (int i = 1; i <= 6 ; i++) {
            if (userEntrance % i == 0){
                System.out.println("Número divisor de " + userEntrance + ":" + i);
            }
        }
        sc.close();

    }
}