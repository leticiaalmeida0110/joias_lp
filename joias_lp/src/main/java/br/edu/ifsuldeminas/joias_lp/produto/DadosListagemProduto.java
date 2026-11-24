
package br.edu.ifsuldeminas.joias_lp.produto;

public record DadosListagemProduto(
    Integer id,
    String nome,
    java.math.BigDecimal valor,
    Integer quantidade,
    String descricao,
    String tipoProduto,
    String material
) {

    public DadosListagemProduto(Produto p) {
        this(
            p.getId(),
            p.getNome(),
            p.getValor(),
            p.getQuantidade(),
            p.getDescricao(),
            p.getTipoProduto().getNome(),
            p.getMaterial().getNome()
        );
    }
}
