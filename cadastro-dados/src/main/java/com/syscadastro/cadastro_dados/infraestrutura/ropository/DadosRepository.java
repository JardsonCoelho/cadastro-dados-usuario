package com.syscadastro.cadastro_dados.infraestrutura.ropository;

import com.syscadastro.cadastro_dados.infraestrutura.entitys.Dados;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;


//Aplicação
public interface DadosRepository extends JpaRepository<Dados, Integer> {

   Optional <Dados> findByEmail(String email);

   @Transactional
   void deleteByEmail(String email);//Caso apresente algum erro ele nao pode deletar o email

}
