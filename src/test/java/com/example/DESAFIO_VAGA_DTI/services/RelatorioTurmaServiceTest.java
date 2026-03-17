package com.example.DESAFIO_VAGA_DTI.services;

import com.example.DESAFIO_VAGA_DTI.dto.AlunoEntrada;
import com.example.DESAFIO_VAGA_DTI.dto.RelatorioTurmaRequisicao;
import com.example.DESAFIO_VAGA_DTI.dto.RelatorioTurmaResposta;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RelatorioTurmaServiceTest {

    private final RelatorioTurmaService relatorioTurmaService = new RelatorioTurmaService();

    @Test
    void deveGerarRelatorioTurma() {
        RelatorioTurmaRequisicao requisicao = new RelatorioTurmaRequisicao(List.of(
                new AlunoEntrada("Joao", List.of(7.0, 8.0, 6.0, 9.0, 10.0), 80.0),
                new AlunoEntrada("Maria", List.of(7.0, 8.0, 6.0, 9.0, 10.0), 70.0)
        ));

        RelatorioTurmaResposta resposta = relatorioTurmaService.gerarRelatorio(requisicao);

        assertEquals(2, resposta.alunos().size());
        assertEquals(5, resposta.mediaTurmaPorDisciplina().size());
        assertEquals(8.0, resposta.mediaGeralTurma());

        assertTrue(resposta.alunosAcimaMediaTurma().isEmpty());
        assertEquals(List.of("Maria"), resposta.alunosAbaixoLimiteFrequencia());
    }
}
