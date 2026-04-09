package lista3_flowgorithm;

import java.util.Scanner;

public class _6_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade;

        System.out.println("Informe sua idade e iremos classificar ela:");
        idade = sc.nextInt();

        if (idade > 0 && idade <= 12) {
            System.out.println("Infantil");
        }
        if (idade > 12 && idade <= 17) {
            System.out.println("Adolescente");

        }
        if (idade >= 18 && idade < 64) {
            System.out.println("Adulto");

        }
        if (idade > 64) {
            System.out.println("Idoso");

        }

    }
}
