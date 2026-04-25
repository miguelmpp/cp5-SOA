package br.com.fiap3espa.auto_escola_3espa.adapter.in.controller;

import br.com.fiap3espa.auto_escola_3espa.adapter.in.controller.request.instrucao.DadosAgendamentoInstrucao;
import br.com.fiap3espa.auto_escola_3espa.adapter.in.controller.request.instrucao.DadosCancelamentoInstrucao;
import br.com.fiap3espa.auto_escola_3espa.adapter.in.controller.response.instrucao.DadosDetalhamentoInstrucao;
import br.com.fiap3espa.auto_escola_3espa.application.core.usecase.AgendaDeInstrucoes;
import br.com.fiap3espa.auto_escola_3espa.application.core.usecase.CancelamentoDeInstrucao;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("instrucoes")
@SecurityRequirement(name = "bearer-key")
public class InstrucaoController {

    @Autowired
    private AgendaDeInstrucoes agenda;

    @Autowired
    private CancelamentoDeInstrucao cancelamento;

    @PostMapping
    @Transactional
    public ResponseEntity<DadosDetalhamentoInstrucao> agendarInstrucoes(
            @RequestBody @Valid DadosAgendamentoInstrucao dados) {
        DadosDetalhamentoInstrucao dto = agenda.agendar(dados);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> cancelarInstrucao(
            @PathVariable Long id,
            @RequestBody @Valid DadosCancelamentoInstrucao dados) {
        cancelamento.cancelar(id, dados);
        return ResponseEntity.noContent().build();
    }
}