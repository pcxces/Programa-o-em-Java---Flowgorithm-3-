package lista3_flowgorithm;

import java.util.Scanner;

public class _9_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int temp;
        System.out.println("Informe a temperatura: ");
        temp = sc.nextInt();

        if (temp < 15) {
            System.out.println("Temperatura está fria");
        }
        if (temp > 15 && temp < 25) {
            System.out.println("Temperatura está agradavel");
        }
        if (temp >= 25) {
            System.out.println("Temperatura está quente");
        }

    }
}
