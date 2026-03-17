package com.example.DESAFIO_VAGA_DTI.services;

import com.example.DESAFIO_VAGA_DTI.dto.AlunoEntrada;
import com.example.DESAFIO_VAGA_DTI.dto.AlunoRelatorio;
import com.example.DESAFIO_VAGA_DTI.dto.RelatorioTurmaRequisicao;
import com.example.DESAFIO_VAGA_DTI.dto.RelatorioTurmaResposta;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RelatorioTurmaService {

    private static final int QUANTIDADE_DISCIPLINAS = 5;
    private static final double NOTA_MINIMA = 0.0;
    private static final double NOTA_MAXIMA = 10.0;
    private static final double FREQUENCIA_MINIMA = 0.0;
    private static final double FREQUENCIA_MAXIMA = 100.0;
    private static final double LIMITE_ALERTA_FREQUENCIA = 75.0;

    public RelatorioTurmaResposta gerarRelatorio(RelatorioTurmaRequisicao requisicao) {
        validarRequisicao(requisicao);

        List<AlunoRelatorio> relatoriosAlunos = new ArrayList<>();

        for (AlunoEntrada aluno : requisicao.alunos()) {
            double mediaNotas = calcularMedia(aluno.notas());
            relatoriosAlunos.add(new AlunoRelatorio(
                    aluno.nome().trim(),
                    arredondar(mediaNotas),
                    arredondar(aluno.frequenciaPercentual())
            ));
        }

        List<Double> mediaTurmaPorDisciplina = calcularMediaTurmaPorDisciplina(requisicao.alunos());
        double mediaGeralTurma = arredondar(calcularMedia(
                relatoriosAlunos.stream().map(AlunoRelatorio::mediaNotas).toList()
        ));

        List<String> alunosAcimaMediaTurma = relatoriosAlunos.stream()
                .filter(aluno -> aluno.mediaNotas() > mediaGeralTurma)
                .map(AlunoRelatorio::nome)
                .toList();

        List<String> alunosAbaixoLimiteFrequencia = relatoriosAlunos.stream()
                .filter(aluno -> aluno.frequenciaPercentual() < LIMITE_ALERTA_FREQUENCIA)
                .map(AlunoRelatorio::nome)
                .toList();

        return new RelatorioTurmaResposta(
                relatoriosAlunos,
                mediaTurmaPorDisciplina,
                mediaGeralTurma,
                alunosAcimaMediaTurma,
                alunosAbaixoLimiteFrequencia
        );
    }

    private List<Double> calcularMediaTurmaPorDisciplina(List<AlunoEntrada> alunos) {
        List<Double> medias = new ArrayList<>();

        for (int indiceDisciplina = 0; indiceDisciplina < QUANTIDADE_DISCIPLINAS; indiceDisciplina++) {
            int indice = indiceDisciplina;
            double media = calcularMedia(alunos.stream().map(aluno -> aluno.notas().get(indice)).toList());
            medias.add(arredondar(media));
        }

        return medias;
    }

    private double calcularMedia(List<Double> valores) {
        return valores.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    private void validarRequisicao(RelatorioTurmaRequisicao requisicao) {
        if (requisicao == null || requisicao.alunos() == null || requisicao.alunos().isEmpty()) {
            throw new IllegalArgumentException("A turma precisa ter pelo menos um aluno.");
        }

        for (AlunoEntrada aluno : requisicao.alunos()) {
            validarAluno(aluno);
        }
    }

    private void validarAluno(AlunoEntrada aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno invalido na lista.");
        }

        if (aluno.nome() == null || aluno.nome().isBlank()) {
            throw new IllegalArgumentException("Todo aluno precisa ter um nome.");
        }

        if (aluno.notas() == null || aluno.notas().size() != QUANTIDADE_DISCIPLINAS) {
            throw new IllegalArgumentException("Cada aluno precisa ter exatamente 5 notas.");
        }

        for (Double nota : aluno.notas()) {
            if (nota == null || nota < NOTA_MINIMA || nota > NOTA_MAXIMA) {
                throw new IllegalArgumentException("As notas devem estar entre 0 e 10.");
            }
        }

        if (aluno.frequenciaPercentual() == null
                || aluno.frequenciaPercentual() < FREQUENCIA_MINIMA
                || aluno.frequenciaPercentual() > FREQUENCIA_MAXIMA) {
            throw new IllegalArgumentException("A frequencia deve estar entre 0% e 100%.");
        }
    }

    private double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
