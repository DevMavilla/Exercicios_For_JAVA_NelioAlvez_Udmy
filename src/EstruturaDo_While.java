import java.util.Locale;
import java.util.Scanner;

public class EstruturaDo_While {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        /*
        Estrutura repetitiva FAÇA ENQUANTO                 do {
                                                                comando 1
                                                                comando 2
                                                            }while(condção);

        O bloco de comandos executa pelo menos uma vez, pois a condição é verificada no final
         */

        char userEntrance;

        do{
            System.out.print("Digite a temperatura em Celsius: ");
            double C = sc.nextDouble();
            double F = 9.0 * C / 5.0 +32.0;
            System.out.printf("Equivalente em Fahrenheit: %.1f%n", F);
            System.out.println("Deseja repetir (S/N)");
            userEntrance = sc.next().charAt(0);

            if(userEntrance == 'n'){
                userEntrance = 'N';
            }

        }while(userEntrance!= 'N');
        System.out.println("Programa finalizado");
    }
}
