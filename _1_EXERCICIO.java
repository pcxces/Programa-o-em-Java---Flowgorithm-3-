package lista3_flowgorithm;

import java.util.Scanner;

public class _1_EXERCICIO {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int salario = 0;

        System.out.println("Informe seu salario: ");
        salario = sc.nextInt();

        if (salario >= 2000) {
            System.out.println("Salario Alto");
        } else {
            System.out.println("Salario baixo");
        }
    }

}
