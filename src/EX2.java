import java.util.Scanner;

public class EX2 {
    public static void main(String[] args){

        /*
        Leia um valor inteiro N.
        Este valor será a quantidade de valores inteiros X que serão lidos em seguida.
        Mostre quantos destes valores X estão dentro do intervalo [10,20] e quantos estão fora do intervalo,
        mostrando essas informações conforme exemplo (use a palavra "in" para dentro do intervalo, e "out" para fora do intervalo).
         */

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número");
        int  N = sc.nextInt();

        int in = 0;
        int out = 0;

        for (int i = 0; i < N; i++){
            System.out.println("Digite um número:");
            int x = sc.nextInt();

            if (x >= 10 && x <= 20){
                System.out.println("(IN) Este número está dentro do padrão 10 - 20");
                in += 1;
            }
            else {
                System.out.println("(OUT) Este número está fora do padrão 10 - 20");
                out += 1;
        }


    }
        System.out.println(in +  " in ");
        System.out.println( out + " out "  );
        sc.close();


    }
}