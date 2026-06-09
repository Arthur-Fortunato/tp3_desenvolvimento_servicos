package com.example.gerenciamento;

import com.example.gerenciamento.entity.Instrutor;
import com.example.gerenciamento.entity.Plano;
import com.example.gerenciamento.repository.InstrutorRepository;
import com.example.gerenciamento.repository.PlanoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DadosIniciais implements CommandLineRunner {
    private final PlanoRepository planoRepository;
    private final InstrutorRepository instrutorRepository;

    public DadosIniciais(PlanoRepository planoRepository, InstrutorRepository instrutorRepository) {
        this.planoRepository = planoRepository;
        this.instrutorRepository = instrutorRepository;
    }

    @Override
    public void run(String... args) {
        Plano basico = new Plano(null, "Básico", 100, null);
        Plano premium = new Plano(null, "Premium", 200, null);
        planoRepository.save(basico);
        planoRepository.save(premium);

        Instrutor instrutor1 = new Instrutor(null, "Arthur", "12345", null);
        Instrutor instrutor2 = new Instrutor(null, "Joao", "54321", null);
        instrutorRepository.save(instrutor1);
        instrutorRepository.save(instrutor2);
    }
}