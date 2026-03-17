package com.example.DESAFIO_VAGA_DTI.dto;

import java.util.List;

public record RelatorioTurmaResposta(
        List<AlunoRelatorio> alunos,
        List<Double> mediaTurmaPorDisciplina,
        double mediaGeralTurma,
        List<String> alunosAcimaMediaTurma,
        List<String> alunosAbaixoLimiteFrequencia
) {
}
