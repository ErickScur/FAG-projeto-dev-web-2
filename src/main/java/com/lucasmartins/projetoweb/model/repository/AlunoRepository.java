package com.lucasmartins.projetoweb.model.repository;

import com.lucasmartins.projetoweb.model.repository.entity.AlunoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlunoRepository extends JpaRepository<AlunoEntity, Integer> {

    List<AlunoEntity> findByTurmaId(int turmaId);
    
    AlunoEntity findByNome(String nome);

}