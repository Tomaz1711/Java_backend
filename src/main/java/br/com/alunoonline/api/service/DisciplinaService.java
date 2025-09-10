package br.com.alunoonline.api.service;

import br.com.alunoonline.api.model.Disciplina;
import br.com.alunoonline.api.repository.DisciplinaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository //ANOTA A INTERFACE
public class DisciplinaService {

    @Autowired //INJETAR
    DisciplinaRepository disciplinaRepository;

    public void criarDisciplina (Disciplina disciplina)
    {disciplinaRepository.save(disciplina);}


    public List<Disciplina> listarDisciplinasDoProf(Long professorId) {
        return disciplinaRepository.findByProfessorId(professorId);
    }
}
