import java.util.Locale;
import java.util.Scanner;


public class EX4 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
           /*
           Fazer um programa para ler um número N.
           Depois leia N pares de números e mostre a divisão do primeiro pelo segundo.
           Se o denominador for igual a zero, mostrar a mensagem "divisao impossivel".
           */

        int N = sc.nextInt();

        for (int i = 0; i < N; i++){

            int par1 = sc.nextInt();
            int par2 = sc.nextInt();


            if(par2 == 0){
                System.out.println("Divisão impossível");
            }
            else {
                double result = (double) par1 / par2;
                System.out.printf("%.2f%n", result);
            }

        }


    }
}