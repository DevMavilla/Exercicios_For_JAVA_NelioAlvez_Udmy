import java.util.Locale;
import java.util.Scanner;


public class EX5 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
           /*
           Ler um valor N.
           Calcular e escrever seu respectivo fatorial.
           Fatorial de N = N * (N-1) * (N-2) * (N-3) * ... * 1.
           Lembrando que, por definição, fatorial de 0 é 1.
           */

        System.out.println("Digite um número inteiro");
        int userEntrance = sc.nextInt();
        int fatorial = 1;

        for (int i = 1; i <= userEntrance; i++) {
            fatorial = fatorial * i;
        }

        System.out.println(fatorial);



    }
}