package br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.controller.dto;

import br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.model.Pessoa;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record PessoaResponse(
        UUID id,

        String nome,

        String apelido,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate nascimento,

        List<String> stack
) {

    public static PessoaResponse criar(Pessoa pessoa) {
        return new PessoaResponse(
                pessoa.getId(),
                pessoa.getNome(),
                pessoa.getApelido(),
                pessoa.getNascimento(),
                pessoa.getStackAsList()
        );
    }

}
