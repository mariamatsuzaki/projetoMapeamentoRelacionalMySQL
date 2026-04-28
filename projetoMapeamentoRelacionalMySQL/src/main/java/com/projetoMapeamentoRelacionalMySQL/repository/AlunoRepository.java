package com.projetoMapeamentoRelacionalMySQL.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoMapeamentoRelacionalMySQL.entity.Aluno;

public interface AlunoRepository extends JpaRepository <Aluno, Long> {

}
