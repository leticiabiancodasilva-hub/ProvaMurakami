package demo.livroapi.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import demo.livroapi.model.Livro;
import demo.livroapi.repository.LivroRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/livros")
@CrossOrigin(origins = "*")
@Tag(name = "Livros", description = "Gerenciamento completo (CRUD) de livros e pontuação de assuntos")
public class LivroController {

    @Autowired
    private LivroRepository repository;

    @GetMapping
    @Operation(summary = "Listar todos os livros", description = "Retorna todos os livros cadastrados no banco MySQL")
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    public List<Livro> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar livro por ID", description = "Consulta um livro específico pelo seu identificador único")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Livro encontrado"),
        @ApiResponse(responseCode = "404", description = "Livro não encontrado para o ID informado")
    })
    public ResponseEntity<Livro> buscarPorId(
            @Parameter(description = "ID do livro a ser buscado", example = "1") @PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Cadastrar novo livro", description = "Salva um novo livro com seus respectivos valores inteiros de assunto")
    @ApiResponse(responseCode = "200", description = "Livro cadastrado com sucesso")
    public Livro cadastrar(@RequestBody Livro livro) {
        return repository.save(livro);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar livro", description = "Atualiza título, autor, páginas e assuntos de um livro existente")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Livro atualizado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Livro não encontrado para atualização")
    })
    public ResponseEntity<Livro> atualizar(
            @Parameter(description = "ID do livro a ser atualizado", example = "1") @PathVariable Long id,
            @RequestBody Livro dados) {
        return repository.findById(id).map(livro -> {
            livro.setTitulo(dados.getTitulo());
            livro.setAutor(dados.getAutor());
            livro.setPaginas(dados.getPaginas());
            if (livro.getAssunto() != null && dados.getAssunto() != null) {
                livro.getAssunto().setFiccao(dados.getAssunto().getFiccao());
                livro.getAssunto().setRomance(dados.getAssunto().getRomance());
                livro.getAssunto().setPolicial(dados.getAssunto().getPolicial());
                livro.getAssunto().setTerror(dados.getAssunto().getTerror());
            } else {
                livro.setAssunto(dados.getAssunto());
            }
            return ResponseEntity.ok(repository.save(livro));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir livro", description = "Remove definitivamente um livro do banco de dados")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Livro excluído com sucesso"),
        @ApiResponse(responseCode = "404", description = "Livro não encontrado para exclusão")
    })
    public ResponseEntity<Void> excluir(
            @Parameter(description = "ID do livro a ser removido", example = "1") @PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}