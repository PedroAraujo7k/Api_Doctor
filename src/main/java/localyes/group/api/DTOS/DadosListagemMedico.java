package localyes.group.api.DTOS;

import localyes.group.api.medico.Especialidade;
import localyes.group.api.medico.Medico;

public record DadosListagemMedico(Long id,String nome, String email, String crm, Especialidade especialidade) {

    public DadosListagemMedico (Medico medico) {
       this(

               medico.getId(),
               medico.getNome(),
               medico.getEmail(),
               medico.getCrm(),
               medico.getEspecialidade()
       );
}


}
