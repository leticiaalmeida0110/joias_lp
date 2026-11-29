
package br.edu.ifsuldeminas.joias_lp.produto;

import java.math.BigDecimal;

import br.edu.ifsuldeminas.joias_lp.material.Material;
import br.edu.ifsuldeminas.joias_lp.tipoproduto.TipoProduto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(nullable = false)
    private Integer quantidade;

    private String descricao;

    @ManyToOne
    @JoinColumn(name = "tipo_produto_id", nullable = false)
    private TipoProduto tipoProduto;

    @ManyToOne
    @JoinColumn(name = "material_id", nullable = false)
    private Material material;

    private boolean ativo;

    public Produto(DadosCadastroProduto dados,
                   TipoProduto tipoProduto,
                   Material material) {

        this.ativo = true;
        this.nome = dados.nome();
        this.valor = dados.valor();
        this.quantidade = dados.quantidade();
        this.descricao = dados.descricao();
        this.tipoProduto = tipoProduto;
        this.material = material;
    }

    public void atualiza(DadosAlteraProduto dados) {

        if (dados.nome() != null)
            this.nome = dados.nome();

        if (dados.valor() != null)
            this.valor = dados.valor();

        if (dados.quantidade() != null)
            this.quantidade = dados.quantidade();

        if (dados.descricao() != null)
            this.descricao = dados.descricao();
    }

    public void remover() {
        this.ativo = false;
    }
    
    public void ativar() {
        this.ativo = true;
    }
}
