package br.com.fiap3espa.auto_escola_3espa.adapter.in.controller.response.instrutor;

import br.com.fiap3espa.auto_escola_3espa.application.core.domain.enums.Especialidade;
import br.com.fiap3espa.auto_escola_3espa.application.core.domain.model.Instrutor;

public record DadosListagemInstrutor(
        Long id,
        String nome,
        String email,
        String cnh,
        Especialidade especialidade
) {
    public DadosListagemInstrutor(Instrutor instrutor) {
        this(
                instrutor.getId(),
                instrutor.getNome(),
                instrutor.getEmail(),
                instrutor.getCnh(),
                instrutor.getEspecialidade()
        );
    }
}