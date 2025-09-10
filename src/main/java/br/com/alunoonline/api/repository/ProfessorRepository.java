package br.com.alunoonline.api.repository;

import br.com.alunoonline.api.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Long> { //INTERFACE E VEM DO  SPRIGDATA E COISAS DA CLASSE JPA
} //CLASSE PROFESSOR E O TIPO DE ID
