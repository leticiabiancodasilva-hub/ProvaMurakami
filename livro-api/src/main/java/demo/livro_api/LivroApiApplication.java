package demo.livro_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
    info = @Info(
        title = "API de Cadastro de Livros e Assuntos",
        version = "1.0",
        description = "Documentação do sistema CRUD desenvolvido com Spring Boot e MySQL"
    )
)
@SpringBootApplication
@ComponentScan(basePackages = {"demo.livro_api", "demo.livroapi"})
@EnableJpaRepositories(basePackages = "demo.livroapi.repository")
@EntityScan(basePackages = "demo.livroapi.model")
public class LivroApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(LivroApiApplication.class, args);
    }
}