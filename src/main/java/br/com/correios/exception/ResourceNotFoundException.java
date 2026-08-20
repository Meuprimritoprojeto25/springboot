package br.com.correios.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resource, Long id) {
        super(resource + " não encontrado(a) para o id " + id + ".");
    }
    public ResourceNotFoundException(String message) {
        super(message);
    }
}