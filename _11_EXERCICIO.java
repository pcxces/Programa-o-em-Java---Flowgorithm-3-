package lista3_flowgorithm;

import java.util.Scanner;

public class _11_EXERCICIO{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Informe um numero e direi se ele é divisivel por 5." );
        num = sc.nextInt();

        if (num%5==0) {
            System.out.println("Este numero é divisivel por 5. ");}

            if (num%5!=0){
                System.out.println("Este numero nao é divisivel por 5. ");

        }


    }
}
