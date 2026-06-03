package br.com.cotiinformatica.api_agenda.exceptions;

public class TarefaNaoEncontradaException extends RuntimeException {

    @Override
    public String getMessage() {
        return "Tarefa não encontrada.";
    }
}
