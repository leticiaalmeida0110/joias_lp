
package br.edu.ifsuldeminas.joias_lp.produto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import br.edu.ifsuldeminas.joias_lp.material.Material;
import br.edu.ifsuldeminas.joias_lp.material.MaterialRepository;
import br.edu.ifsuldeminas.joias_lp.tipoproduto.TipoProduto;
import br.edu.ifsuldeminas.joias_lp.tipoproduto.TipoProdutoRepository;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoRepository repository;

    @Autowired
    private TipoProdutoRepository tipoRepository;

    @Autowired
    private MaterialRepository materialRepository;

    @PostMapping
    public ResponseEntity cadastrar(@RequestBody @Valid DadosCadastroProduto dados) {

        TipoProduto tipo = buscarTipo(dados.tipoProdutoId());
        Material material = buscarMaterial(dados.materialId());

        Produto produto = new Produto(dados, tipo, material);

        repository.save(produto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new DadosListagemProduto(produto));
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemProduto>> listar(
            @PageableDefault(size = 10, sort = {"nome"}) Pageable paginacao) {

        var pagina = repository.findAllByAtivoTrue(paginacao)
                .map(DadosListagemProduto::new);

        return ResponseEntity.ok(pagina);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosListagemProduto> consultar(@PathVariable Integer id) {

        Produto produto = repository.findById(id)
                .filter(p -> p.isAtivo())
                .orElseThrow(() -> new RuntimeException("Produto não encontrado."));

        return ResponseEntity.ok(new DadosListagemProduto(produto));
    }

    @PutMapping
    public ResponseEntity alterar(@RequestBody @Valid DadosAlteraProduto dados) {

        Produto produto = repository.findById(dados.id())
                .filter(p -> p.isAtivo())
                .orElseThrow(() -> new RuntimeException("Produto não encontrado."));

        produto.atualiza(dados);

        if (dados.tipoProdutoId() != null) {
            produto.setTipoProduto(buscarTipo(dados.tipoProdutoId()));
        }

        if (dados.materialId() != null) {
            produto.setMaterial(buscarMaterial(dados.materialId()));
        }

        repository.save(produto);

        return ResponseEntity.ok(new DadosListagemProduto(produto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity excluir(@PathVariable Integer id) {

        Produto produto = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado."));

        produto.remover();
        repository.save(produto);

        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/ativar")
    public ResponseEntity ativar(@PathVariable Integer id) {

        Produto produto = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado."));

        produto.ativar();
        repository.save(produto);

        return ResponseEntity.ok(new DadosListagemProduto(produto));
    }

    private TipoProduto buscarTipo(Integer id) {
        return tipoRepository.findById(id)
                .filter(t -> t.isAtivo())
                .orElseThrow(() -> new RuntimeException("Tipo de produto não encontrado."));
    }

    private Material buscarMaterial(Integer id) {
        return materialRepository.findById(id)
                .filter(m -> m.isAtivo())
                .orElseThrow(() -> new RuntimeException("Material não encontrado."));
    }
}
