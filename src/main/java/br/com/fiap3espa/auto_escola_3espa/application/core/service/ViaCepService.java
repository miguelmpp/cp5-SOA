package br.com.fiap3espa.auto_escola_3espa.application.core.service;

import br.com.fiap3espa.auto_escola_3espa.adapter.in.controller.response.endereco.DadosEnderecoCep;
import br.com.fiap3espa.auto_escola_3espa.exception.type.instrucao.ValidacaoException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ViaCepService {

    private static final String VIA_CEP_URL = "https://viacep.com.br/ws/{cep}/json/";

    private final RestTemplate restTemplate = new RestTemplate();

    public DadosEnderecoCep buscarEnderecoPorCep(String cep) {
        String cepLimpo = cep.replaceAll("[^0-9]", "");

        if (cepLimpo.length() != 8) {
            throw new ValidacaoException("CEP inválido. Informe exatamente 8 dígitos numéricos.");
        }

        DadosEnderecoCep resposta = restTemplate.getForObject(
                VIA_CEP_URL,
                DadosEnderecoCep.class,
                cepLimpo
        );

        if (resposta == null || Boolean.TRUE.equals(resposta.erro())) {
            throw new ValidacaoException("CEP não encontrado: " + cepLimpo);
        }

        return resposta;
    }
}