package com.seuprojeto.usuarios.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// Classe de configuração do Spring
@Configuration
public class CorsConfig {

    // Registra um Bean que customiza as configurações de CORS
    @Bean
    public WebMvcConfigurer corsConfigurer() {

        // Retorna uma implementação anônima de WebMvcConfigurer
        return new WebMvcConfigurer() {

            @Override
            public void addCorsMappings(CorsRegistry registry) {

                // Aplica CORS para todas as rotas da aplicação
                registry.addMapping("/**")

                        // Permite requisições apenas do frontend local (ex: Vite)
                        .allowedOrigins("http://localhost:5173")

                        // Métodos HTTP permitidos
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")

                        // Permite todos os headers
                        .allowedHeaders("*")

                        // Permite envio de cookies/autenticação
                        .allowCredentials(true)

                        // Tempo (em segundos) que o navegador pode cachear a configuração
                        .maxAge(3600);
            }
        };
    }
}