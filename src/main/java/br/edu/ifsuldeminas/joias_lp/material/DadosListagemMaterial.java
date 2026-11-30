
package br.edu.ifsuldeminas.joias_lp.material;

public record DadosListagemMaterial(
    Integer id,
    String nome,
    String descricao
) {

    public DadosListagemMaterial(Material material) {
        this(
            material.getId(),
            material.getNome(),
            material.getDescricao()
        );
    }
}
