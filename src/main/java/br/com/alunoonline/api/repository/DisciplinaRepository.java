package br.com.alunoonline.api.repository;

import br.com.alunoonline.api.model.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//@Repository //CONTRATO(DENTTRO DESSA INTER PRA ESSA CLASSE) QUE VAI EXTENDER JPA
//public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {

import java.util.List;

@Repository
public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
    List<Disciplina> findByProfessorId(Long professorId);
}
