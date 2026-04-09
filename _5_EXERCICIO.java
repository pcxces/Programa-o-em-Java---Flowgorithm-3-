package lista3_flowgorithm;

import java.util.Scanner;

public class _5_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade;

        System.out.println("Informe sua idade, e iremos verificar se pode votar ou não");
        idade = sc.nextInt();

        if (idade>=16){
            System.out.println("Sua idade pode votar");
        }
        if (idade<16){
            System.out.println("Sua idade não pode votar!");
        }
    }
}
