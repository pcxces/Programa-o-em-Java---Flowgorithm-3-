package lista3_flowgorithm;

import java.util.Scanner;

public class _4_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade;

        System.out.println("Informe sua idade:");
        idade = sc.nextInt();

        if (idade<18){
            System.out.println("Menor de idade");
        }
        if (idade>=18){
            System.out.println("Maior de idade");
        }

    }
}
