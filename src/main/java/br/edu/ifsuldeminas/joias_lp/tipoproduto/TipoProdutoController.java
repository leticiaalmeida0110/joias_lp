
package br.edu.ifsuldeminas.joias_lp.tipoproduto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tipos-produtos")
public class TipoProdutoController {

    @Autowired
    private TipoProdutoRepository repository;

    @PostMapping
    public ResponseEntity cadastrar(
            @RequestBody @Valid DadosCadastroTipoProduto dados) {

        TipoProduto tipo = new TipoProduto(dados);

        repository.save(tipo);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new DadosListagemTipoProduto(tipo));
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemTipoProduto>> listar(
            @PageableDefault(size = 10, sort = {"nome"}) Pageable paginacao) {

        var pagina = repository.findAllByAtivoTrue(paginacao)
                .map(DadosListagemTipoProduto::new);

        return ResponseEntity.ok(pagina);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosListagemTipoProduto> consultar(
            @PathVariable Integer id) {

        TipoProduto tipo = repository.findById(id)
                .filter(t -> t.isAtivo())
                .orElseThrow(() -> new RuntimeException("Tipo de produto não encontrado."));

        return ResponseEntity.ok(new DadosListagemTipoProduto(tipo));
    }

    @PutMapping
    public ResponseEntity alterar(
            @RequestBody @Valid DadosAlteraTipoProduto dados) {

        TipoProduto tipo = repository.findById(dados.id())
                .filter(t -> t.isAtivo())
                .orElseThrow(() -> new RuntimeException("Tipo de produto não encontrado."));

        tipo.atualiza(dados);
        repository.save(tipo);

        return ResponseEntity.ok(new DadosListagemTipoProduto(tipo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity excluir(@PathVariable Integer id) {

        TipoProduto tipo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de produto não encontrado."));

        tipo.remover();
        repository.save(tipo);

        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/ativar")
    public ResponseEntity ativar(@PathVariable Integer id) {

        TipoProduto tipo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de produto não encontrado."));

        tipo.ativar();
        repository.save(tipo);

        return ResponseEntity.ok(new DadosListagemTipoProduto(tipo));
    }
    
}
