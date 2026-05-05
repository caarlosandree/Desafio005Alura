package br.com.api.services;

import java.util.Scanner;

public class Ex001 {
    public static void exercicio1() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro número: ");
        int n1 = scanner.nextInt();
        System.out.println("Digite o segundo número: ");
        int n2 = scanner.nextInt();

        try {
            double resultado = ((double)n1 / n2);
            System.out.println("A divisão dos números é: " + resultado);
        } catch (ArithmeticException e) {
            System.err.println("Erro: divisão por zero não é permitida!");
            System.err.println("Tente novamente!");
        }
    }
}
