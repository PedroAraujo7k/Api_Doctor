package localyes.group.api.DTOS;

import jakarta.validation.constraints.NotNull;
import localyes.group.api.endereco.DadosEndereco;

public record DadosAtualizacaoMedico(
        @NotNull
        Long id,
        String nome,
        String email,
        String telefone,
        DadosEndereco endereco) {


}
