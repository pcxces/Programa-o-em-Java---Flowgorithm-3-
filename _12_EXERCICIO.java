package lista3_flowgorithm;

import java.util.Scanner;

public class _12_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n1, n2, n3;
        System.out.println("Infome três números e iremos informar qual é o maior e qual é o menor:");
        n1 = sc.nextInt();
        n2 = sc.nextInt();
        n3 = sc.nextInt();

        if (n1 > n2 && n1 > n3) {
            System.out.println("O número maior é o: " + n1);
        }
        if (n2 > n3 && n2 > n1) {
            System.out.println("O número maior é o: " + n2);
        }
        if (n3 > n1 && n3 > n2) {
            System.out.println("O número menor é o: " +n3);
        }
        if (n1 < n2 && n1 < n3) {
            System.out.println("O número menor é o: " + n1);
        }
        if (n2 < n3 && n2 < n1) {
            System.out.println("O número menor é o: " + n2);
        }
        if (n3 < n1 && n3 < n2) {
            System.out.println("O número menor é o: " +n3);
        }

    }
}
