package demo.livroapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Entity
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título é obrigatório")
    @Schema(description = "Título da obra", example = "Dom Casmurro")
    private String titulo;

    @Schema(description = "Nome do autor", example = "Machado de Assis")
    @NotBlank(message = "O autor é obrigatório")
    private String autor;

    @NotNull(message = "O número de páginas é obrigatório")
    @Schema(description = "Quantidade total de páginas", example = "256")
    private Integer paginas;

    @Enumerated   
    @Schema(description = "Pontuação inteira por gênero/assunto do livro")
    private Assunto assunto;
}