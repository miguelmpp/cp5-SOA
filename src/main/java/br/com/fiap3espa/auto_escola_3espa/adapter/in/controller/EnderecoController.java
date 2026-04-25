package br.com.fiap3espa.auto_escola_3espa.adapter.in.controller;

import br.com.fiap3espa.auto_escola_3espa.adapter.in.controller.response.endereco.DadosEnderecoCep;
import br.com.fiap3espa.auto_escola_3espa.application.core.service.ViaCepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("enderecos")
public class EnderecoController {

    @Autowired
    private ViaCepService viaCepService;

    @GetMapping("/{cep}")
    public ResponseEntity<DadosEnderecoCep> buscarEnderecoPorCep(@PathVariable String cep) {
        DadosEnderecoCep endereco = viaCepService.buscarEnderecoPorCep(cep);
        return ResponseEntity.ok(endereco);
    }
}