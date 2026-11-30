package br.edu.ifsuldeminas.joias_lp.produto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DadosCadastroProduto(

    @NotBlank(message = "O nome deve ser informado.")
    String nome,

    @NotNull(message = "O valor deve ser informado.")
    @DecimalMin(value = "0.01", message = "O valor deve ser maior que zero.")
    BigDecimal valor,

    @NotNull(message = "A quantidade deve ser informada.")
    @Min(value = 0, message = "A quantidade não pode ser negativa.")
    Integer quantidade,

    @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres.")
    String descricao,

    @NotNull(message = "O tipo do produto deve ser informado.")
    Integer tipoProdutoId,

    @NotNull(message = "O material deve ser informado.")
    Integer materialId

) {
}
