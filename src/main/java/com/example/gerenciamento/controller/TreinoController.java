package com.example.gerenciamento.controller;

import com.example.gerenciamento.entity.Treino;
import com.example.gerenciamento.service.TreinoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/treinos")
public class TreinoController {
    @Autowired
    private TreinoService treinoService;

    public TreinoController(TreinoService treinoService) {
        this.treinoService = treinoService;
    }

    @PostMapping("/{instrutorId}")
    public Treino cadastrarTreino(@RequestBody Treino treino, @PathVariable Long instrutorId) {
        return treinoService.cadastrarTreino(treino, instrutorId);
    }
}