package br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.controller.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

public record PessoaRequest(
        @NotBlank
        @Size(max = 100)
        String nome,

        @NotBlank
        @Size(max = 32)
        String apelido,

        @NotNull
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate nascimento,

        List<@NotBlank @Size(max = 32) String> stack
) { }
