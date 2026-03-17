package com.example.DESAFIO_VAGA_DTI.controller;

import com.example.DESAFIO_VAGA_DTI.dto.RelatorioTurmaRequisicao;
import com.example.DESAFIO_VAGA_DTI.dto.RelatorioTurmaResposta;
import com.example.DESAFIO_VAGA_DTI.services.RelatorioTurmaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/relatorios")
public class RelatorioTurmaController {

    private final RelatorioTurmaService relatorioTurmaService;

    public RelatorioTurmaController(RelatorioTurmaService relatorioTurmaService) {
        this.relatorioTurmaService = relatorioTurmaService;
    }

    @PostMapping("/alunos")
    public ResponseEntity<RelatorioTurmaResposta> gerarRelatorio(@RequestBody RelatorioTurmaRequisicao requisicao) {
        return ResponseEntity.ok(relatorioTurmaService.gerarRelatorio(requisicao));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> tratarErroValidacao(IllegalArgumentException erro) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("erro", erro.getMessage()));
    }
}
