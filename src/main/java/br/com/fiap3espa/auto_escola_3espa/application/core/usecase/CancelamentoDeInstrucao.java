package br.com.fiap3espa.auto_escola_3espa.application.core.usecase;

import br.com.fiap3espa.auto_escola_3espa.adapter.in.controller.request.instrucao.DadosCancelamentoInstrucao;
import br.com.fiap3espa.auto_escola_3espa.adapter.out.repository.persistence.InstrucaoRepository;
import br.com.fiap3espa.auto_escola_3espa.application.core.domain.model.Instrucao;
import br.com.fiap3espa.auto_escola_3espa.exception.type.instrucao.ValidacaoException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CancelamentoDeInstrucao {

    @Autowired
    private InstrucaoRepository instrucaoRepository;

    public void cancelar(Long idInstrucao, DadosCancelamentoInstrucao dados) {
        Instrucao instrucao = instrucaoRepository.findById(idInstrucao)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Instrução não encontrada para o ID informado."
                ));

        if (Boolean.TRUE.equals(instrucao.getCancelada())) {
            throw new ValidacaoException("Essa instrução já foi cancelada.");
        }

        if (LocalDateTime.now().plusHours(24).isAfter(instrucao.getData())) {
            throw new ValidacaoException("Instrução só pode ser cancelada com antecedência mínima de 24 horas.");
        }

        instrucao.cancelar(dados.motivo());
    }
}