package br.edu.ifsuldeminas.joias_lp.produto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record DadosAlteraProduto(

    @NotNull
    Integer id,

    String nome,

    @DecimalMin(value = "0.01")
    BigDecimal valor,

    @Min(value = 0)
    Integer quantidade,

    @Size(max = 500)
    String descricao,

    Integer tipoProdutoId,

    Integer materialId

) {
}
