package lista3_flowgorithm;

import java.util.Scanner;

public class _3_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int temp;
        System.out.println("Insira a temperatura: ");
        temp = sc.nextInt();

        if (temp > 40) {
            System.out.println("Temperatura extremamente alta ");
        }

        if (temp < 40) {
            System.out.println("Temperatura dentro dos limites normais ");

        }

    }
}
