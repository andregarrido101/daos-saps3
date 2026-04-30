package com.daos.saps3.infrastructure.entrypoiny.rest.input;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Saps3Input {

    // 1. Identificação
    private String nomePaciente;
    private Integer idade;
    private String sexo;
    private Double peso;

    // 2. Admissão
    private String tipoAdmissao;
    private String origemPaciente;
    private String internacaoCirurgica;
    private Integer tempoInternacao;

    // 3. Comorbidades
    private String imunossupressao;
    private String cancer;
    private String insuficienciaCardiaca;
    private String doencaRenal;
    private String observacoesComorbidades;

    // 4. Sinais vitais
    private Integer frequenciaCardiaca;
    private Integer pressaoArterialSistolica;
    private Double temperatura;
    private Integer escalaGlasgow;

    // 5. Oxigenação
    private Double pao2;
    private Double fio2;
    private String ventilacaoMecanica;
    private String suporteVasoativo;

    // 6. Laboratório
    private Double creatinina;
    private Double bilirrubina;
    private Integer plaquetas;
    private Double leucocitos;
    private Double ph;
    private Double sodio;
    private Double potassio;
    private Double lactato;

    // 7. Contexto clínico
    private String diagnosticoPrincipal;
    private String motivoInternacao;
    private String observacoes;

    public int calcularScoreTotal() {
        return 16 + // offset base
                scoreIdade() +
                scoreTipoAdmissao() +
                scoreComorbidades() +
                scoreFrequenciaCardiaca() +
                scorePressao() +
                scoreGlasgow() +
                scoreTemperatura() +
                scoreCreatinina() +
                scoreBilirrubina() +
                scoreLeucocitos() +
                scorePlaquetas() +
                scorePH() +
                scoreOxigenacao() +
                scoreVasoativo();
    }

    private int scoreIdade() {
        if (idade == null) return 0;
        if (idade < 40) return 0;
        if (idade < 60) return 5;
        if (idade < 70) return 9;
        if (idade < 75) return 13;
        if (idade < 80) return 15;
        return 18;
    }

    private int scoreTipoAdmissao() {
        if ("urgencia".equals(tipoAdmissao)) return 3;
        if ("emergencia".equals(tipoAdmissao)) return 5;
        return 0;
    }

    private int scoreComorbidades() {
        int score = 0;

        if ("sim".equals(cancer)) score += 6;
        if ("sim".equals(imunossupressao)) score += 5;
        if ("sim".equals(insuficienciaCardiaca)) score += 4;
        if ("sim".equals(doencaRenal)) score += 4;

        return score;
    }

    private int scoreFrequenciaCardiaca() {
        if (frequenciaCardiaca == null) return 0;
        if (frequenciaCardiaca < 120) return 0;
        if (frequenciaCardiaca < 160) return 5;
        return 7;
    }

    private int scorePressao() {
        if (pressaoArterialSistolica == null) return 0;
        if (pressaoArterialSistolica >= 120) return 0;
        if (pressaoArterialSistolica >= 70) return 3;
        if (pressaoArterialSistolica >= 40) return 8;
        return 11;
    }

    private int scoreGlasgow() {
        if (escalaGlasgow == null) return 0;
        if (escalaGlasgow >= 13) return 0;
        if (escalaGlasgow >= 7) return 2;
        if (escalaGlasgow >= 6) return 7;
        if (escalaGlasgow >= 5) return 10;
        return 15;
    }

    private int scoreTemperatura() {
        if (temperatura == null) return 0;
        if (temperatura >= 35) return 0;
        return 7;
    }

    private int scoreCreatinina() {
        if (creatinina == null) return 0;
        if (creatinina < 1.2) return 0;
        if (creatinina < 2.0) return 2;
        if (creatinina < 3.5) return 7;
        return 8;
    }

    private int scoreBilirrubina() {
        if (bilirrubina == null) return 0;
        if (bilirrubina < 2.0) return 0;
        if (bilirrubina < 6.0) return 4;
        return 5;
    }

    private int scoreLeucocitos() {
        if (leucocitos == null) return 0;
        if (leucocitos < 15000) return 0;
        return 2;
    }

    private int scorePlaquetas() {
        if (plaquetas == null) return 0;
        if (plaquetas >= 100) return 0;
        if (plaquetas >= 50) return 5;
        if (plaquetas >= 20) return 8;
        return 13;
    }

    private int scorePH() {
        if (ph == null) return 0;
        if (ph > 7.25) return 0;
        return 3;
    }

    private int scoreOxigenacao() {
        if (pao2 == null) return 0;

        if ("sim".equals(ventilacaoMecanica)) {
            if (fio2 == null || fio2 == 0) return 0;
            double ratio = pao2 / fio2;
            if (ratio < 100) return 11;
            return 7;
        } else {
            if (pao2 < 60) return 5;
            return 0;
        }
    }

    private int scoreVasoativo() {
        return "sim".equals(suporteVasoativo) ? 4 : 0;
    }

    public double calcularMortalidade(int score) {
        double logit = -5.0 + (0.08 * score);
        return 1 / (1 + Math.exp(-logit));
    }
}