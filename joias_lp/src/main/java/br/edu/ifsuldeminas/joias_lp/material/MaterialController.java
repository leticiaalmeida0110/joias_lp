
package br.edu.ifsuldeminas.joias_lp.material;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/materiais")
public class MaterialController {

    @Autowired
    private MaterialRepository repository;

    @PostMapping
    public ResponseEntity cadastrar(
            @RequestBody @Valid DadosCadastroMaterial dados) {

        Material material = new Material(dados);

        repository.save(material);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new DadosListagemMaterial(material));
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemMaterial>> listar(
            @PageableDefault(size = 10, sort = {"nome"}) Pageable paginacao) {

        var pagina = repository.findAllByAtivoTrue(paginacao)
                .map(DadosListagemMaterial::new);

        return ResponseEntity.ok(pagina);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosListagemMaterial> consultar(
            @PathVariable Integer id) {

        Material material = repository.findById(id)
                .filter(m -> m.isAtivo())
                .orElseThrow(() -> new RuntimeException("Material não encontrado."));

        return ResponseEntity.ok(new DadosListagemMaterial(material));
    }

    @PutMapping
    public ResponseEntity alterar(
            @RequestBody @Valid DadosAlteraMaterial dados) {

        Material material = repository.findById(dados.id())
                .filter(m -> m.isAtivo())
                .orElseThrow(() -> new RuntimeException("Material não encontrado."));

        material.atualiza(dados);
        repository.save(material);

        return ResponseEntity.ok(new DadosListagemMaterial(material));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity excluir(@PathVariable Integer id) {

        Material material = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material não encontrado."));

        material.remover();
        repository.save(material);

        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/ativar")
    public ResponseEntity ativar(@PathVariable Integer id) {

        Material material = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material não encontrado."));

        material.ativar();
        repository.save(material);

        return ResponseEntity.ok(new DadosListagemMaterial(material));
    }
}
