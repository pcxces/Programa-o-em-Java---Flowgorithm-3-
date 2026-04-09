package lista3_flowgorithm;

import java.util.Scanner;

public class _14_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int nota;
        System.out.println("Informe sua nota, e iremos falar se foi aprovado ou não:");
        nota = sc.nextInt();

        if (nota >= 7) {
            System.out.println("Aprovado");
        } else if (nota < 7) {
            System.out.println("Reprovado");
        }
    }
}
