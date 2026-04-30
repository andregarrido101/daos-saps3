package com.daos.saps3.domain.entity;

import java.time.LocalDateTime;

public class Saps3 {

    private final int pontuacao;
    private final double mortalidade;
    private final LocalDateTime dataCalculo;

    public Saps3(int pontuacao, double mortalidade, LocalDateTime dataCalculo) {
        this.pontuacao = pontuacao;
        this.mortalidade = mortalidade;
        this.dataCalculo = dataCalculo;
    }

    public int getPontuacao() {
        return pontuacao;
    }

    public double getMortalidade() {
        return mortalidade;
    }

    public LocalDateTime getDataCalculo() {
        return dataCalculo;
    }
}