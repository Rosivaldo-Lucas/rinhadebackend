package br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.config;

import br.com.rosivaldolucas.rinhadebackend.rinhadebackend2023.model.Pessoa;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;

@EnableCaching
@Configuration
public class CacheConfig {

    @Bean
    public RedisTemplate<String, Pessoa> redisTemplate(RedisConnectionFactory redisConnectionFactory) {
        RedisTemplate<String, Pessoa> redisTemplate = new RedisTemplate<>();
        redisTemplate.setConnectionFactory(redisConnectionFactory);

        return redisTemplate;
    }

}
