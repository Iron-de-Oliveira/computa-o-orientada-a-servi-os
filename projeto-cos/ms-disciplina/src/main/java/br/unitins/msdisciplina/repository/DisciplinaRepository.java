package br.unitins.msdisciplina.repository;

import br.unitins.msdisciplina.model.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
    // O Spring Data JPA cria automaticamente métodos como findAll, findById e save.
}
