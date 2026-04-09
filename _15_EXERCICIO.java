package lista3_flowgorithm;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class _15_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n1, n2, n3;
        System.out.println("Informe um número e irei falar se ele pode formar um triangulo ou não");
        n1 = sc.nextInt();
        n2 = sc.nextInt();
        n3 = sc.nextInt();

        if (n1 + n2 > n3) {
            System.out.println(" Os numeros podem formar um triangulo");
        } else {
            System.out.println("Nao formam um triangulo.");
        }


    }
}
