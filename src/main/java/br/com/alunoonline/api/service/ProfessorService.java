package br.com.alunoonline.api.service;

import br.com.alunoonline.api.model.Aluno;
import br.com.alunoonline.api.model.Professor;
import br.com.alunoonline.api.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service //PARA O SPRIG SABER Q ISSO É SERVICE
public class ProfessorService {

    @Autowired
    ProfessorRepository professorRepository;

    public void CriarProfessor (Professor professor) {professorRepository.save(professor);} //VARIAVEL DA CLASSE?

    public List<Professor> listarTodosProfessores() {return professorRepository.findAll();}

    public Optional<Professor> buscarProfessoresId(Long id) {return professorRepository.findById(id);}

    public void deletarProfessorPeloId (Long id) {professorRepository.deleteById(id);}

    public void atualizarProfessorpeloId(Long id,Professor professor) {
        Optional<Professor> professorDoBancoDeDados = buscarProfessoresId(id);
        if (professorDoBancoDeDados.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Aluno não encontrado no banco de dados");
        }
        Professor professorEditado = professorDoBancoDeDados.get();
        professorEditado.setNome(professor.getNome());
        professorEditado.setEmail(professor.getEmail());
        professorEditado.setCPF(professor.getCPF());
        professorRepository.save(professor);
    }

}
