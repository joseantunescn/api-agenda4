package br.com.cotiinformatica.api_agenda.repositories;

import br.com.cotiinformatica.api_agenda.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

    // consult all the categories of a user
    List<Categoria> findByUsuarioId(UUID usuarioId);

    // consult a category by id and user id
    Optional<Categoria> findByIdAndUsuarioId(Integer id, UUID usuarioId);;


}
