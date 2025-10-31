package com.lucasmartins.projetoweb.controller;

import com.lucasmartins.projetoweb.controller.dto.AlunoDto;
import com.lucasmartins.projetoweb.controller.dto.TurmaDto;
import com.lucasmartins.projetoweb.service.TurmaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/turmas")
public class TurmaController {

    private final TurmaService turmaService;

    public TurmaController(TurmaService turmaService) {
        this.turmaService = turmaService;
    }

    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public TurmaDto cadastrarTurma(@RequestBody TurmaDto turmaDto) {
        return turmaService.cadastrarTurma(turmaDto);
    }

    @GetMapping("/{turmaId}")
    @ResponseStatus(code = HttpStatus.OK)
    public TurmaDto buscarTurmaPorId(@PathVariable int turmaId) {
        return turmaService.findById(turmaId);
    }

    @GetMapping("/nome/{nome}")
    @ResponseStatus(code = HttpStatus.OK)
    public TurmaDto buscarTurmaPorNome(@PathVariable String nome) {
        return turmaService.findByNome(nome);
    }

    @PostMapping("/{turmaId}")
    @ResponseStatus(code = HttpStatus.CREATED)
    public List<AlunoDto> adicionarAlunosATurma(@PathVariable int turmaId, @RequestBody List<AlunoDto> alunos) {
        return turmaService.adicionarAlunosATurma(turmaId, alunos);
    }

    @PostMapping("/{turmaId}/aluno")
    @ResponseStatus(code = HttpStatus.CREATED)
    public AlunoDto adicionarAlunoATurma(@PathVariable int turmaId, @RequestBody AlunoDto aluno) {
        return turmaService.adicionarAlunoATurma(turmaId, aluno);
    }

    @GetMapping("/{turmaId}/alunos")
    @ResponseStatus(code = HttpStatus.OK)
    public List<AlunoDto> buscarAlunosDaTurma(@PathVariable int turmaId) {
        return turmaService.buscarAlunosDaTurma(turmaId);
    }

    @GetMapping("/alunos/{alunoId}")
    @ResponseStatus(code = HttpStatus.OK)
    public AlunoDto buscarAlunoPorId(@PathVariable int alunoId) {
        return turmaService.buscarAlunoPorId(alunoId);
    }

    @GetMapping("/alunos/nome/{nome}")
    @ResponseStatus(code = HttpStatus.OK)
    public AlunoDto buscarAlunoPorNome(@PathVariable String nome) {
        return turmaService.buscarAlunoPorNome(nome);
    }
}
