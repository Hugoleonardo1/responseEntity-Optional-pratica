package com.projetoHospedagem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoHospedagem.entity.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long>{

}
