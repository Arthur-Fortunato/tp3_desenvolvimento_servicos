package com.example.gerenciamento.service;

import com.example.gerenciamento.entity.Instrutor;
import com.example.gerenciamento.entity.Treino;
import com.example.gerenciamento.repository.InstrutorRepository;
import com.example.gerenciamento.repository.TreinoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TreinoService {
    @Autowired
    private TreinoRepository treinoRepository;
    @Autowired
    private InstrutorRepository instrutorRepository;

    public TreinoService(TreinoRepository treinoRepository, InstrutorRepository instrutorRepository) {
        this.treinoRepository = treinoRepository;
        this.instrutorRepository = instrutorRepository;
    }

    public Treino cadastrarTreino(Treino treino, Long instrutorId) {
        Instrutor instrutor = instrutorRepository.findById(instrutorId).orElseThrow(() -> new RuntimeException("Instrutor não encontrado."));
        treino.setInstrutor(instrutor);
        return treinoRepository.save(treino);
    }
}