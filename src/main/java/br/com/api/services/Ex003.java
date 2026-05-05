package br.com.api.services;

import br.com.api.exceptions.ErroConsultaGitHubException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class ex003 {
    public static void exercicio3() {
        Scanner scanner = new Scanner(System.in);
        IO.println("Digite o nome do usuário do Github: ");
        String username = scanner.nextLine();

        HttpClient client = HttpClient.newHttpClient();

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.github.com/users/" + username))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                IO.println("Usuário encontrado com sucesso!");
                IO.println(response.body());
            } else {
                throw new ErroConsultaGitHubException("Usuário '" + username + "' não encontrado no GitHub.");
            }
        } catch (ErroConsultaGitHubException e) {
            IO.println("Erro ao consultar usuário: " + e.getMessage());
            IO.println("Por favor, verifique se o nome do usuário está correto e tente novamente.");
        } catch (Exception e) {
            IO.println("Ocorreu um erro inesperado: " + e.getMessage());
        }
    }
}
