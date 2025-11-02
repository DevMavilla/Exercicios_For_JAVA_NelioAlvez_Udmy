import java.util.Locale;
import java.util.Scanner;


public class EX7 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
           /*
           Fazer um programa para ler um número inteiro positivo N.
           O programa deve então mostrar na tela N linhas, começando de 1 até N.
           Para cada linha, mostrar o número da linha, depois o quadrado e o cubo do valor, conforme exemplo.
           */

        System.out.println("Digite um número inteiro e positivo:");
        int userEntrance = sc.nextInt();

        for (int i = 1; i <= userEntrance ; i++) {

            int first = i;
            int second = i * i;
            int third = i * i * i;
            System.out.printf("%d %d %d%n", first, second, third);
        }
        sc.close();
    }
}