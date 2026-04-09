package lista3_flowgorithm;

import java.util.Scanner;

public class _13_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year;
        System.out.println("Informe um ano, e irei falar se é bissexto ou não:");
        year = sc.nextInt();

        if (year % 4 == 0) {
            System.out.println("O ano é bissexto");
        } else if (year % 100 != 0) {
            System.out.println("O ano não é bissexto");
        }
    }
}
