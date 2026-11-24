
package br.edu.ifsuldeminas.joias_lp.tipoproduto;

public record DadosListagemTipoProduto(
    Integer id,
    String nome,
    String descricao
) {

    public DadosListagemTipoProduto(TipoProduto tipo) {
        this(
            tipo.getId(),
            tipo.getNome(),
            tipo.getDescricao()
        );
    }
}
