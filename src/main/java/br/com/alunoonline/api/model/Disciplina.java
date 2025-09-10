package br.com.alunoonline.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Disciplina implements Serializable { //OBJETO DA CLASSE

    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)

    private Long id;

    private String nome;

    private Integer cargahoraria;

    @ManyToOne //RELACIONAMENTO DE CARDINALIDADE ENTRE (REF) CLASSE E ATRIBUTO
    @JoinColumn(name = "professor_id") //CHAVE PRIMARIA DE PROF AGORA É A ESTRANGEIRA DE DISC, LOGO DIZ QUEM É O PROF DA DISC
    private Professor professor; //ATRIBUTO - SEMPRE A PALVRA ANTES DO TO REF CLASSE

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getCargahoraria() {
        return cargahoraria;
    }

    public void setCargahoraria(Integer cargahoraria) {
        this.cargahoraria = cargahoraria;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
}
