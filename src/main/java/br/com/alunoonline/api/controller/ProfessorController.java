package br.com.alunoonline.api.controller;

import br.com.alunoonline.api.model.Aluno;
import br.com.alunoonline.api.model.Professor;
import br.com.alunoonline.api.service.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController // CRIAR A ARQUITETURA DE COMUNICACAO ENTRE OS FRONT E BACK
@RequestMapping("/professores")// MAPEANDO E REQUISIÇÃO DE PROFESSORES E QUEM COMANDA É ESSE CONTROLLER
public class ProfessorController { //CRIANDO OS ENDPOINTS DO PROFESSOR

    @Autowired
    ProfessorService professorService;

    @PostMapping //REQUISIÇÃO
    @ResponseStatus(HttpStatus.CREATED) //RESPOSTA
    public void CriarProfessor (@RequestBody Professor professor){ //SPRING MANDA A TRADUCAO REQUEST - P TIPO DO OBJETO E p VARIAVEL
        professorService.CriarProfessor(professor);

    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Professor> listarTodosProfessores(){
        return professorService.listarTodosProfessores();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Optional<Professor> buscarProfessorId(@PathVariable Long id) {
        return professorService.buscarProfessoresId(id);

    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarProfessorPeloid(@PathVariable Long id){
        professorService.deletarProfessorPeloId(id);

    }
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizarProfessorPeloid (@PathVariable Long id, @RequestBody Professor professor) {
        professorService.atualizarProfessorpeloId(id, professor);
    }
}
