package br.com.alunoonline.api.repository;

import br.com.alunoonline.api.model.Aluno;
import br.com.alunoonline.api.model.MatriculaAluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {


    List<Aluno> findByNomeAndEmail(String nome, String email);

    @Query("select a from Aluno a " +
            "where a.nome=:nome " +
            "and " +
            "a.email=:email")
    List<Aluno> buscarAlunoNomeEmail(@Param("nome") String nome,
                                     @Param("email") String email);

    @Query ("SELECT a FROM Aluno a WHERE a.nome=:nome")
    List<Aluno> findByNome(@Param("nome") String nome);

    @Query("SELECT m FROM MatriculaAluno m JOIN m.disciplina d WHERE d.nome = :nome")
    List<MatriculaAluno> findMatriculasByDisciplina(@Param("nome")String nome);
}
