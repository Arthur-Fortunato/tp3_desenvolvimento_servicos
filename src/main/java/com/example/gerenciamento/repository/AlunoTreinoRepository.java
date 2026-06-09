package com.example.gerenciamento.repository;

import com.example.gerenciamento.entity.AlunoTreino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoTreinoRepository extends JpaRepository<AlunoTreino, Long> {
}