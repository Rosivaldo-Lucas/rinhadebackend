package br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;

@Entity
@Table(name = "pessoa_tb")
public class Pessoa implements Serializable {

    @Id
    private UUID id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "apelido", unique = true)
    private String apelido;

    @Column(name = "nascimento")
    private LocalDate nascimento;

    @Column(name = "stack")
    private String stack;

    @Column(name = "search", columnDefinition = "TEXT")
    private String search;

    protected Pessoa() {
        this.id = UUID.randomUUID();
    }

    public static Pessoa criar(UUID id, String nome, String apelido, LocalDate nascimento, List<String> stack) {
        Pessoa pessoa = new Pessoa();
        pessoa.id = id;
        pessoa.nome = nome;
        pessoa.apelido = apelido;
        pessoa.nascimento = nascimento;

        if (stack != null && !stack.isEmpty()) {
            pessoa.stack = String.join(",", stack);
        } else {
            pessoa.stack = null;
        }

        pessoa.search = pessoa.nome + " " + pessoa.apelido + " " + (pessoa.stack != null ? pessoa.stack : "");

        return pessoa;
    }

    public static Pessoa criar(String nome, String apelido, LocalDate nascimento, List<String> stack) {
        Pessoa pessoa = new Pessoa();
        pessoa.nome = nome;
        pessoa.apelido = apelido;
        pessoa.nascimento = nascimento;

        if (stack != null && !stack.isEmpty()) {
            pessoa.stack = String.join(",", stack);
        } else {
            pessoa.stack = null;
        }

        pessoa.search = pessoa.nome + " " + pessoa.apelido + " " + (pessoa.stack != null ? pessoa.stack : "");

        return pessoa;
    }

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getApelido() {
        return apelido;
    }

    public LocalDate getNascimento() {
        return nascimento;
    }

    public String getStack() {
        return stack;
    }

    public List<String> getStackAsList() {
        if (this.stack != null) {
            return Arrays.asList(this.stack.split(","));
        }

        return new ArrayList<>();
    }

    public String getSearch() {
        return this.search;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pessoa pessoa = (Pessoa) o;
        return Objects.equals(id, pessoa.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

}
