package br.com.fiap3espa.auto_escola_3espa.adapter.in.controller.response.endereco;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DadosEnderecoCep(

        String cep,

        String logradouro,

        String complemento,

        String bairro,

        String localidade,

        String uf,

        @JsonProperty("erro")
        Boolean erro

) {}