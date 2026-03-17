package com.example.DESAFIO_VAGA_DTI.dto;

import java.util.List;

public record AlunoEntrada(
        String nome,
        List<Double> notas,
        Double frequenciaPercentual
) {
}
