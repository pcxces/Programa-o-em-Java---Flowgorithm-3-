package lista3_flowgorithm;

import java.util.Scanner;

public class _8_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;

        System.out.println("Digite um numero e direi se ele é positivo ou negativo:");
        num = sc.nextInt();

        if (num > 0) {
            System.out.println("Este numero é positivo.");
        }
        if (num < 0) {
            System.out.println("Este numero é negativo.");
        }
    }
}
