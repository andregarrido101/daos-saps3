package com.daos.saps3.application.usecase;

import com.daos.saps3.domain.entity.Saps3;
import com.daos.saps3.infrastructure.entrypoiny.rest.input.Saps3Input;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CalcularSaps3UseCase {

    public Saps3 execute(Saps3Input input) {

        // 1. Validar entrada mínima
        validar(input);

        // 2. Calcular score
        int score = input.calcularScoreTotal();

        // 3. Calcular mortalidade
        double mortalidade = calcularMortalidade(score);

        // 4. Criar entidade de saída
        return new Saps3(
                score,
                mortalidade,
                LocalDateTime.now()
        );
    }

    private void validar(Saps3Input input) {

        if (input == null) {
            throw new IllegalArgumentException("Input não pode ser nulo");
        }

        if (input.getIdade() == null) {
            throw new IllegalArgumentException("Idade é obrigatória");
        }

        // Você pode ir adicionando regras depois
    }

    private double calcularMortalidade(int score) {
        double logit = -5.0 + (0.08 * score);
        return 1 / (1 + Math.exp(-logit));
    }
}