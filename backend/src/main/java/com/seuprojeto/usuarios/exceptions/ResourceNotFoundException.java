package com.seuprojeto.usuarios.exceptions;

// Exceção personalizada para quando um recurso não é encontrado no sistema
// Ex: produto não encontrado, usuário inexistente, etc.
public class ResourceNotFoundException extends RuntimeException {

    // Construtor que recebe a mensagem de erro
    public ResourceNotFoundException(String message) {

        // Chama o construtor da classe pai (RuntimeException)
        // para armazenar a mensagem
        super(message);
    }
}