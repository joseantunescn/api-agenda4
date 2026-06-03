package br.com.cotiinformatica.api_agenda.dtos;

import java.time.LocalDate;
import java.time.LocalTime;

public record TarefaResponse(
        Integer id, //ID da tarefa
        String titulo, //Título da tarefa
        LocalDate data, //Data da tarefa
        LocalTime hora, //Hora da tarefa
        String prioridade, //Prioridade da tarefa
        Boolean finalizado, //Finalizado?
        CategoriaResponse categoria //Categoria da tarefa
) {
}
