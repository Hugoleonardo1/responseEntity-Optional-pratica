package com.projetoHospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoHospedagem.entity.Funcionario;
import com.projetoHospedagem.repository.FuncionarioRepository;

@Service
public class FuncionarioService {
	
	private final FuncionarioRepository funcionarioRepository;
	
	public FuncionarioService (FuncionarioRepository funcionarioRepository) {
		this.funcionarioRepository = funcionarioRepository;
	}
	
	public List<Funcionario> buscarTodosFuncionarios() {
		return funcionarioRepository.findAll();
	}
	public Funcionario buscarFuncionarioPorId(Long id) {
		Optional<Funcionario> funcionario = funcionarioRepository.findById(id);
		return funcionario.orElse(null);
	}
	public Funcionario salvarFuncionario(Funcionario funcionario) {
		return funcionarioRepository.save(funcionario);
	}
	public Funcionario atualizarFuncionario(Long id, Funcionario funcionario) {
		Optional<Funcionario> funcionarioOptional = funcionarioRepository.findById(id);
		if(funcionarioOptional.isPresent()) {
			funcionario.setId(id);
			return funcionarioRepository.save(funcionario);
		}
		else {
			return (null);
		}
	}
	public boolean apagarFuncionario(Long id) {
		Optional <Funcionario> funcionarioOptional = funcionarioRepository.findById(id);
		if(funcionarioOptional.isPresent()) {
			funcionarioRepository.deleteById(id);
			return true;
		}
		else {
			return false;
		}
	}
}
