import java.util.Locale;
import java.util.Scanner;


public class EX3 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
           /*
             - Leia um valor inteiro N par representar o numero de casos que virão a seguir
             - Cada caso de teste consiste me 3 valores  reais, cada um deles com uma casa decimal.
             - Apresente a média ponderada para cada um destes conjuntos de 3 valores
             - Sende que o primeiro valor tem peso 2, o segundo peso 3 e o terceiro peso 5.
           */
        System.out.print("Digite um número de 1 a 3: ");
        int valueN = sc.nextInt();

        double[] pesos = {2.0, 3.0, 5.0};
        double firstNumber, secondNumber, thirdNumber;

        for (int i = 0; i < valueN; i++) {
            System.out.print("Digite " + valueN + " números com ponto EX.: 6.5\n");

            System.out.println("Digite o primeiro EX: 0.5");
            firstNumber = sc.nextDouble();

            System.out.println("Digite o segundo EX: 0.5");
            secondNumber = sc.nextDouble();

            System.out.println("Digite o terceiro EX: 0.5");
            thirdNumber = sc.nextDouble();

            double mediaPonderada = (firstNumber * pesos[0] + secondNumber * pesos[1] + thirdNumber * pesos[2]) / 10;
            System.out.printf("A média ponderada de %.1f%n, %.1f%n e %.1f%n  é de: %.1f%n", firstNumber, secondNumber, thirdNumber, mediaPonderada);

        }
        sc.close();
    }
}