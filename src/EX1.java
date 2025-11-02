import java.util.Scanner;

public class EX1 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número");
       int  x = sc.nextInt();

       for (int i = 0; i < x; i++){
           if (i % 2 != 0){
               System.out.println(i);
           }
       }


    }
}