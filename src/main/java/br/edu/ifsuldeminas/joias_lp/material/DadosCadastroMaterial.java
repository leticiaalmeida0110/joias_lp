
package br.edu.ifsuldeminas.joias_lp.material;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DadosCadastroMaterial(

    @NotBlank(message = "O nome deve ser informado.")
    @Size(max = 100)
    String nome,

    @Size(max = 300)
    String descricao

) {
}
