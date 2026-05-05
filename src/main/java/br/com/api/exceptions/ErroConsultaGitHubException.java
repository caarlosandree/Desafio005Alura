package br.com.api.exceptions;

public class ErroConsultaGitHubException extends RuntimeException {
    
    public ErroConsultaGitHubException(String message) {
        super(message);
    }
    
    public ErroConsultaGitHubException(String message, Throwable cause) {
        super(message, cause);
    }
}
