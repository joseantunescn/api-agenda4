package br.com.cotiinformatica.api_agenda.dtos;

import java.time.LocalDate;
import java.time.LocalTime;

public record TarefaRequest(
        String titulo, //Título da tarefa
        LocalDate data, //Data da tarefa
        LocalTime hora, //Hora da tarefa
        String prioridade, //Prioridade da tarefa
        Boolean finalizado, //Finalizado?
        Integer categoriaId //ID da categoria (Foreign key)
) {
}
