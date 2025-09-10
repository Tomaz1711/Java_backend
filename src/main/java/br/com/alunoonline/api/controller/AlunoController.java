package br.com.alunoonline.api.controller;

import br.com.alunoonline.api.dtos.AlunoResponseDTO;
import br.com.alunoonline.api.model.Aluno;
import br.com.alunoonline.api.service.AlunoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Optional;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/alunos")
public class AlunoController {

    @Autowired
    AlunoService alunoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarAluno(@RequestBody @Valid Aluno aluno){alunoService.criarAluno(aluno);
        log.info("Iniciando a criação de aluno {}", aluno);
        alunoService.criarAluno(aluno);
    }

    @GetMapping ("/paginada")
    @ResponseStatus(HttpStatus.OK)
    public Page<AlunoResponseDTO> listarTodosAlunos(Pageable pageable){
        log.info("Consulta Alunos Paginados");
        alunoService.listarTodosAlunos();

        return (Page<AlunoResponseDTO>) alunoService.
                listarTodosAlunosPaginado(pageable);
    }

    @GetMapping("/nome/{nome}/email/{email}")
    @ResponseStatus(HttpStatus.OK)
    public List<Aluno> buscarAlunoPorNomeEmail(@PathVariable String nome,
                                               @PathVariable String email) {
        log.info("Buscando Alunos");
    return alunoService.listarPorNomeEmail(nome,email);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Optional<Aluno> buscarAlunoId(@PathVariable Long id) {
        log.info("Aluno deletado");
        return alunoService.buscarAlunoPeloId(id);

    }

    @DeleteMapping("/{id}") // MAPEAR
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarAlunoPeloId(@PathVariable Long id)
    {
        log.info("Aluno deletado");
        alunoService.deletarAlunoPeloId(id);

    }
    @PutMapping("/{id}") //BARRA É PRINCIPIO DA URL E ID NAS ASPAS É UM VALOR ATRAVES DE UMA VARIAVEL
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizarAlunoporid(@PathVariable Long id, @RequestBody Aluno aluno)
    {
        log.info("Atualizando");
        alunoService.atualizarAlunopeloId(id, aluno); //PARAMENTROS OU VARIAVEL OU OBJETO
    }
}


