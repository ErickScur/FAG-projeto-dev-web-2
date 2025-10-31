package com.lucasmartins.projetoweb.service;

import com.lucasmartins.projetoweb.controller.dto.AlunoDto;
import com.lucasmartins.projetoweb.controller.dto.TurmaDto;
import com.lucasmartins.projetoweb.model.repository.AlunoRepository;
import com.lucasmartins.projetoweb.model.repository.TurmaRepository;
import com.lucasmartins.projetoweb.model.repository.entity.AlunoEntity;
import com.lucasmartins.projetoweb.model.repository.entity.TurmaEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TurmaService {

    private final TurmaRepository turmaRepository;
    private final AlunoRepository alunoRepository;

    public TurmaService(TurmaRepository turmaRepository, AlunoRepository alunoRepository) {
        this.turmaRepository = turmaRepository;
        this.alunoRepository = alunoRepository;
    }

    public TurmaDto cadastrarTurma(TurmaDto turmaDto) {
        final TurmaEntity turmaEntity = new TurmaEntity();
        turmaEntity.setNome(turmaDto.getNome());
        turmaEntity.setCurso(turmaDto.getCurso());
        turmaEntity.setPeriodo(turmaDto.getPeriodo());

        final TurmaEntity turmaCadastrada = turmaRepository.save(turmaEntity);

        List<AlunoEntity> alunosEntities = new ArrayList<>();
        if (turmaDto.getAlunos() != null) {
            for (AlunoDto alunoDto : turmaDto.getAlunos()) {
                AlunoEntity alunoEntity = new AlunoEntity();
                alunoEntity.setNome(alunoDto.getNome());
                alunoEntity.setTurma(turmaCadastrada);
                alunosEntities.add(alunoRepository.save(alunoEntity));
            }
        }

        final TurmaDto turmaDtoCadastrada = new TurmaDto();
        turmaDtoCadastrada.setId(turmaCadastrada.getId());
        turmaDtoCadastrada.setNome(turmaCadastrada.getNome());
        turmaDtoCadastrada.setCurso(turmaCadastrada.getCurso());
        turmaDtoCadastrada.setPeriodo(turmaCadastrada.getPeriodo());

        List<AlunoDto> alunosDtos = new ArrayList<>();
        for (AlunoEntity alunoEntity : alunosEntities) {
            AlunoDto alunoDto = new AlunoDto();
            alunoDto.setId(alunoEntity.getId());
            alunoDto.setNome(alunoEntity.getNome());
            alunosDtos.add(alunoDto);
        }
        turmaDtoCadastrada.setAlunos(alunosDtos);

        return turmaDtoCadastrada;
    }

    public TurmaDto findById(int turmaId) {
        final Optional<TurmaEntity> turmaEntity = turmaRepository.findById(turmaId);
        if (turmaEntity.isEmpty()) {
            throw new RuntimeException("Turma nao encontrada");
        }
        final TurmaDto turmaDto = new TurmaDto();
        turmaDto.setId(turmaEntity.get().getId());
        turmaDto.setNome(turmaEntity.get().getNome());
        turmaDto.setCurso(turmaEntity.get().getCurso());
        turmaDto.setPeriodo(turmaEntity.get().getPeriodo());

        return turmaDto;
    }


    public TurmaDto findByNome(String nome) {
        final TurmaEntity turma = turmaRepository.findByNome(nome);
        if (turma == null) {
            throw new RuntimeException("Turma nao encontrada");
        }
        final TurmaDto turmaDto = new TurmaDto();
        turmaDto.setId(turma.getId());
        turmaDto.setNome(turma.getNome());
        turmaDto.setCurso(turma.getCurso());
        turmaDto.setPeriodo(turma.getPeriodo());

        return turmaDto;
    }

    public List<AlunoDto> adicionarAlunosATurma(int turmaId, List<AlunoDto> alunosDto) {
        final Optional<TurmaEntity> turmaEntity = turmaRepository.findById(turmaId);
        if (turmaEntity.isEmpty()) {
            throw new RuntimeException("Turma nao encontrada");
        }

        List<AlunoDto> alunosCadastrados = new ArrayList<>();
        for (AlunoDto alunoDto : alunosDto) {
            AlunoEntity alunoEntity = new AlunoEntity();
            alunoEntity.setNome(alunoDto.getNome());
            alunoEntity.setTurma(turmaEntity.get());
            
            AlunoEntity alunoCadastrado = alunoRepository.save(alunoEntity);
            
            AlunoDto alunoDtoCadastrado = new AlunoDto();
            alunoDtoCadastrado.setId(alunoCadastrado.getId());
            alunoDtoCadastrado.setNome(alunoCadastrado.getNome());
            alunosCadastrados.add(alunoDtoCadastrado);
        }
        
        return alunosCadastrados;
    }

    public AlunoDto adicionarAlunoATurma(int turmaId, AlunoDto alunoDto) {
        final Optional<TurmaEntity> turmaEntity = turmaRepository.findById(turmaId);
        if (turmaEntity.isEmpty()) {
            throw new RuntimeException("Turma nao encontrada");
        }

        AlunoEntity alunoEntity = new AlunoEntity();
        alunoEntity.setNome(alunoDto.getNome());
        alunoEntity.setTurma(turmaEntity.get());
        
        AlunoEntity alunoCadastrado = alunoRepository.save(alunoEntity);
        
        AlunoDto alunoDtoCadastrado = new AlunoDto();
        alunoDtoCadastrado.setId(alunoCadastrado.getId());
        alunoDtoCadastrado.setNome(alunoCadastrado.getNome());
        
        return alunoDtoCadastrado;
    }

    public List<AlunoDto> buscarAlunosDaTurma(int turmaId) {
        List<AlunoEntity> alunosEntity = alunoRepository.findByTurmaId(turmaId);
        
        List<AlunoDto> alunosDto = new ArrayList<>();
        for (AlunoEntity alunoEntity : alunosEntity) {
            AlunoDto alunoDto = new AlunoDto();
            alunoDto.setId(alunoEntity.getId());
            alunoDto.setNome(alunoEntity.getNome());
            alunosDto.add(alunoDto);
        }
        
        return alunosDto;
    }

    public AlunoDto buscarAlunoPorId(int alunoId) {
        final Optional<AlunoEntity> alunoEntity = alunoRepository.findById(alunoId);
        if (alunoEntity.isEmpty()) {
            throw new RuntimeException("Aluno nao encontrado");
        }
        
        AlunoDto alunoDto = new AlunoDto();
        alunoDto.setId(alunoEntity.get().getId());
        alunoDto.setNome(alunoEntity.get().getNome());
        
        return alunoDto;
    }

    public AlunoDto buscarAlunoPorNome(String nome) {
        final AlunoEntity alunoEntity = alunoRepository.findByNome(nome);
        if (alunoEntity == null) {
            throw new RuntimeException("Aluno nao encontrado");
        }
        
        AlunoDto alunoDto = new AlunoDto();
        alunoDto.setId(alunoEntity.getId());
        alunoDto.setNome(alunoEntity.getNome());
        
        return alunoDto;
    }
}
