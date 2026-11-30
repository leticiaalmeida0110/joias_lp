
package br.edu.ifsuldeminas.joias_lp.tipoproduto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DadosAlteraTipoProduto(

    @NotNull
    Integer id,

    @Size(min = 1, max = 100)
    String nome,

    @Size(max = 300)
    String descricao

) {
}
