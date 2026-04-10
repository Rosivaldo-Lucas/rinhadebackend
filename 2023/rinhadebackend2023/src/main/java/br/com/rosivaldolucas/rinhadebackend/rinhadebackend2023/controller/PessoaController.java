package br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.controller;

import br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.controller.dto.PessoaRequest;
import br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.controller.dto.PessoaResponse;
import br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.model.Pessoa;
import br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.service.PessoaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    private final PessoaService pessoaService;

    public PessoaController(PessoaService pessoaService) {
        this.pessoaService = pessoaService;
    }

    @GetMapping
    public ResponseEntity<List<PessoaResponse>> listar(@RequestParam("t") String termo) {
        List<PessoaResponse> response = this.pessoaService.listar(termo)
                .stream()
                .map(PessoaResponse::criar)
                .toList();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{pessoaId}")
    public ResponseEntity<PessoaResponse> buscar(@PathVariable UUID pessoaId) {
        Pessoa pessoa = this.pessoaService.buscar(pessoaId);
        PessoaResponse response = PessoaResponse.criar(pessoa);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<PessoaResponse> criar(@RequestBody @Valid PessoaRequest request) {
        Pessoa pessoa = this.pessoaService.criar(request);
        PessoaResponse response = PessoaResponse.criar(pessoa);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(pessoa.getId())
                .toUri();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .location(location)
                .body(response);
    }

}
