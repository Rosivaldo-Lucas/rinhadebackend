package br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.repository;

import br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.model.Pessoa;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class PessoaRepositoryJdbc {

    private final JdbcTemplate jdbcTemplate;

    public PessoaRepositoryJdbc(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Pessoa> findAll(String termo) {
        String sql = """
            SELECT id, nome, apelido, nascimento, stack
            FROM pessoa_tb p
            WHERE
                p.search LIKE ?
            LIMIT 50
        """;

        String like = "%" + termo + "%";

        return this.jdbcTemplate.query(sql, this.pessoaRowMapper, like);
    }

    public Optional<Pessoa> findById(UUID pessoaId) {
        String query = "SELECT id, nome, apelido, nascimento, stack FROM pessoa_tb WHERE id = ?";

        try {
            Pessoa pessoa = this.jdbcTemplate.queryForObject(query, this.pessoaRowMapper, pessoaId);

            return Optional.of(pessoa);
        } catch (EmptyResultDataAccessException exception) {
            return Optional.empty();
        }
    }

    public boolean save(Pessoa pessoa) {
        String insertQuery = "INSERT INTO pessoa_tb (id, nome, apelido, nascimento, stack, search) values (?, ?, ?, ?, ?, ?)";
        try {
            this.jdbcTemplate.update(
                    insertQuery,
                    pessoa.getId(),
                    pessoa.getNome(),
                    pessoa.getApelido(),
                    pessoa.getNascimento(),
                    pessoa.getStack(),
                    pessoa.getSearch()
            );

            return true;
        } catch (DuplicateKeyException exception) {
            return false;
        }
    }

    private final RowMapper<Pessoa> pessoaRowMapper = (rs, _) -> {
        String stackStr = rs.getString("stack");

        List<String> stack = (stackStr == null || stackStr.isBlank())
                ? Collections.emptyList()
                : Arrays.asList(stackStr.split(","));

        return Pessoa.criar(
                rs.getObject("id", UUID.class),
                rs.getString("nome"),
                rs.getString("apelido"),
                rs.getDate("nascimento").toLocalDate(),
                stack
        );
    };

}
