package br.com.fiap3espa.auto_escola_3espa.adapter.in.controller.response.instrutor;

import br.com.fiap3espa.auto_escola_3espa.adapter.in.controller.request.endereco.DadosEndereco;
import br.com.fiap3espa.auto_escola_3espa.application.core.domain.enums.Especialidade;
import br.com.fiap3espa.auto_escola_3espa.application.core.domain.model.Instrutor;

public record DadosDetalhamentoInstrutor(
        Long id,
        Boolean ativo,
        String nome,
        String email,
        String telefone,
        String cnh,
        Especialidade especialidade,
        DadosEndereco endereco
) {
    public DadosDetalhamentoInstrutor(Instrutor instrutor) {
        this(
                instrutor.getId(),
                instrutor.getAtivo(),
                instrutor.getNome(),
                instrutor.getEmail(),
                instrutor.getTelefone(),
                instrutor.getCnh(),
                instrutor.getEspecialidade(),
                new DadosEndereco(
                        instrutor.getEndereco().getLogradouro(),
                        instrutor.getEndereco().getNumero(),
                        instrutor.getEndereco().getComplemento(),
                        instrutor.getEndereco().getBairro(),
                        instrutor.getEndereco().getCidade(),
                        instrutor.getEndereco().getUf(),
                        instrutor.getEndereco().getCep()
                )
        );
    }
}