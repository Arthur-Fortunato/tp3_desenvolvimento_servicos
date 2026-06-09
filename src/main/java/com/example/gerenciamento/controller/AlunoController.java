package com.example.gerenciamento.controller;

import com.example.gerenciamento.entity.Aluno;
import com.example.gerenciamento.service.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {
    @Autowired
    private AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping("/{planoId}")
    public Aluno cadastrarAluno(@RequestBody Aluno aluno, @PathVariable Long planoId) {
        return alunoService.cadastrarAluno(aluno, planoId);
    }

    @GetMapping("/AlunosAtivos")
    public List<Aluno> listarAlunosAtivos() {
        return alunoService.listarAlunosAtivos();
    }
}