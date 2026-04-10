package br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.service;

import br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.controller.dto.PessoaRequest;
import br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.exception.PessoaApelidoJaCadastradoException;
import br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.exception.PessoaNaoEncontradaException;
import br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.model.Pessoa;
import br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.repository.PessoaRepositoryJdbc;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PessoaService {

    private final PessoaRepositoryJdbc pessoaRepositoryJdbc;
    private final RedisTemplate<String, Pessoa> redisTemplate;

    public PessoaService(PessoaRepositoryJdbc pessoaRepositoryJdbc, RedisTemplate<String, Pessoa> redisTemplate) {
        this.pessoaRepositoryJdbc = pessoaRepositoryJdbc;
        this.redisTemplate = redisTemplate;
    }

    public List<Pessoa> listar(String termo) {
        return this.pessoaRepositoryJdbc.findAll(termo);
    }

    public Pessoa buscar(UUID pessoaId) {
        Pessoa cachedPessoa = this.redisTemplate.opsForValue().get(pessoaId.toString());

        if (cachedPessoa != null) {
            return cachedPessoa;
        }

        return this.pessoaRepositoryJdbc
                .findById(pessoaId)
                .orElseThrow(() -> new PessoaNaoEncontradaException("pessoa de id " + "'" + pessoaId + "' não encontrada"));
    }

    public Pessoa criar(PessoaRequest request) {
        if (this.redisTemplate.opsForValue().get(request.apelido()) != null) {
            throw new PessoaApelidoJaCadastradoException("apelido " + "'" + request.apelido() + "' já cadastrado");
        }

        Pessoa novaPessoa = Pessoa.criar(request.nome(), request.apelido(), request.nascimento(), request.stack());

        this.redisTemplate.opsForValue().set(novaPessoa.getApelido(), novaPessoa);
        this.redisTemplate.opsForValue().set(novaPessoa.getId().toString(), novaPessoa);

        this.pessoaRepositoryJdbc.save(novaPessoa);

        return novaPessoa;
    }

}
