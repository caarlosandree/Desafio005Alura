package br.com.api.services;

import java.util.Scanner;

import br.com.api.exceptions.SenhaInvalidaException;
import br.com.api.models.User;

public class Ex002 {
    public static void exercicio2() {
        Scanner scanner = new Scanner(System.in);

        IO.println("Digite o Username: ");
        String username = scanner.nextLine();
        try {
            if (username.length() < 6) {
                throw new SenhaInvalidaException("Username deve ter pelo menos 6 caracteres");
            }
        } catch (Exception e) {
            IO.println(e.getMessage());
            return;
        }
        IO.println("Digite a Senha: ");
        String password = scanner.nextLine();
        try {
            if (password.length() < 8) {
                throw new SenhaInvalidaException("Senha deve ter pelo menos 8 caracteres");
            }
            if (!password.matches(".*[a-z].*") || !password.matches(".*[A-Z].*") || !password.matches(".*[0-9].*")) {
                throw new SenhaInvalidaException("Senha deve conter pelo menos 1 letra minuscula, 1 letra maiuscula e 1 numero.");
            }
            if (!password.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) {
                throw new SenhaInvalidaException("Senha deve conter ao menos 1 caracter especial.");
            }
        } catch (Exception e) {
            IO.println(e.getMessage());
            return;
        }

        User user = new User(username, password);
        IO.println("Parabéns, usuário " + user.getUsername() + " criado com sucesso!");
    }
}
