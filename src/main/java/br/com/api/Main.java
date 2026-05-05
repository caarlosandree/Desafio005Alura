package br.com.api;

import br.com.api.services.Ex001;
import br.com.api.services.Ex002;
import br.com.api.services.ex003;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        IO.println("Escolha o exercicio: ");
        int exercicio = scanner.nextInt();

        switch (exercicio) {
            case 1:
                Ex001.exercicio1();
                break;
            case 2:
                Ex002.exercicio2();
                break;
            case 3:
                ex003.exercicio3();
                break;
        }
    }
}
