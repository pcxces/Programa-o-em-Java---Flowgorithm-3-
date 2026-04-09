package lista3_flowgorithm;

import javax.swing.*;
import java.util.Scanner;

public class _2_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int preco = 0;

        System.out.println("Digite o valor: ");
        preco = sc.nextInt();

        if (preco <=100) {
            double soma = (preco*0.9);
            System.out.println("Desconto aplicado com sucesso! Novo valor: " +soma);
        }
        if (preco>100){
            System.out.println("Compra realizada com sucesso!");
        }





    }
}
