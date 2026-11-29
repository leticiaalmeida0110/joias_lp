
package br.edu.ifsuldeminas.joias_lp.tipoproduto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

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
@Table(name = "tipo_produto")
public class TipoProduto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;

    private String descricao;

    private boolean ativo;

    public TipoProduto(DadosCadastroTipoProduto dados) {
        this.ativo = true;
        this.nome = dados.nome();
        this.descricao = dados.descricao();
    }

    public void atualiza(DadosAlteraTipoProduto dados) {
        if (dados.nome() != null)
            this.nome = dados.nome();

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
