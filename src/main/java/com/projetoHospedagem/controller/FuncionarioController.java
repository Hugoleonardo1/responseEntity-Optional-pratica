package com.projetoHospedagem.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoHospedagem.entity.Funcionario;
import com.projetoHospedagem.service.FuncionarioService;

@RestController
@RequestMapping("/funcionario")
public class FuncionarioController {
	
	private final FuncionarioService funcionarioService;

	public FuncionarioController(FuncionarioService funcionarioService) {
		this.funcionarioService = funcionarioService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Funcionario> buscarFuncionarioPorId(@PathVariable Long Id) {
		Funcionario funcionario = funcionarioService.buscarFuncionarioPorId(Id);
		if (funcionario != null) {
			return ResponseEntity.ok(funcionario);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping
	public ResponseEntity<List<Funcionario>> buscarTodosFuncionarios() {
		List<Funcionario> funcionario = funcionarioService.buscarTodosFuncionarios();
		return ResponseEntity.ok(funcionario);
	}

	@PostMapping
	public ResponseEntity<Funcionario> salvarUsuario(@RequestBody Funcionario funcionario) {
		Funcionario savefuncionario = funcionarioService.salvarFuncionario(funcionario);
		return ResponseEntity.status(HttpStatus.CREATED).body(savefuncionario);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Funcionario> alterarFuncionario(@PathVariable Long id, @RequestBody Funcionario funcionario) {
		Funcionario atualizarFuncionario = funcionarioService.atualizarFuncionario(id, funcionario);
		if (atualizarFuncionario != null) {
			return ResponseEntity.ok(atualizarFuncionario);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagarFuncionario(@PathVariable Long id) {
		boolean apagado = funcionarioService.apagarFuncionario(id);
		if (apagado) {
			return ResponseEntity.noContent().build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}


