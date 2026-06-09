package com.example.gerenciamento.service;

import com.example.gerenciamento.entity.Aluno;
import com.example.gerenciamento.entity.Plano;
import com.example.gerenciamento.repository.AlunoRepository;
import com.example.gerenciamento.repository.PlanoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {
    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private PlanoRepository planoRepository;

    public AlunoService(AlunoRepository alunoRepository, PlanoRepository planoRepository) {
        this.alunoRepository = alunoRepository;
        this.planoRepository = planoRepository;
    }

    public Aluno cadastrarAluno(Aluno aluno, Long planoId) {
        Plano plano = planoRepository.findById(planoId).orElseThrow(() -> new RuntimeException("Plano não encontrado."));
        aluno.setPlano(plano);
        return alunoRepository.save(aluno);
    }

    public List<Aluno> listarAlunosAtivos() {
        return alunoRepository.findByStatusTrue();
    }
}