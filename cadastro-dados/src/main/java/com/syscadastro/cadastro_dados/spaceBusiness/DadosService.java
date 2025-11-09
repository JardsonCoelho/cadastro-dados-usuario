package com.syscadastro.cadastro_dados.spaceBusiness;


import com.syscadastro.cadastro_dados.infraestrutura.entitys.Dados;
import com.syscadastro.cadastro_dados.infraestrutura.ropository.DadosRepository;
import org.springframework.stereotype.Service;

@Service
public class DadosService {

    private final DadosRepository repository;

    public DadosService(DadosRepository repository){
        this.repository = repository;
    }

    public void salvarDados (Dados dados){
        repository.saveAndFlush(dados);
    }

    public Dados buscarDadosPorEmail(String email){

        return  repository.findByEmail(email).orElseThrow(() -> new RuntimeException("Nemhum email foi localizado"));

    }

    public void deletarDadosPorEmail(String email){
        repository.deleteByEmail(email);
    }


    public void atualizarDadosPorId (Integer id, Dados dados){
        Dados dadoEntity = repository.findById(id).orElseThrow(() ->
        new RuntimeException("Dados não encontrados")); //caso oemail nao exista ele aplica o RuntimeException

        Dados dadosAtualizado = Dados.builder()
                .email(dados.getEmail() != null ? dados.getNome() :
                        dadoEntity.getEmail())
                .nome(dados.getNome() != null ? dados.getNome() :
                         dadoEntity.getNome())
                .id(dadoEntity.getId())
                .build();


        repository.saveAndFlush(dadosAtualizado);

    }

  //  public void salvarDados(Dados dados) {
   // }
}