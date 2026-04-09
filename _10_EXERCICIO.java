package lista3_flowgorithm;

import java.util.Scanner;

public class _10_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n1, n2;
        System.out.println("Informe dois números e irei informar se eles são iguais:");
        n1 = sc.nextInt();
        n2 = sc.nextInt();

        if (n1 == n2) {
            System.out.println("Os números são iguais");
        } else if (n1 !=n2) {
            System.out.println("Esses números não são iguais");
        }
    }
}
