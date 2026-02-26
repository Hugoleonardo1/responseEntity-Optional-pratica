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

import com.projetoHospedagem.entity.Aposento;
import com.projetoHospedagem.service.AposentoService;

@RestController
@RequestMapping("/aposento")
public class AposentoController {

	private final AposentoService aposentoService;

	public AposentoController(AposentoService aposentoService) {
	    this.aposentoService = aposentoService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Aposento> buscarAposentoPorId(@PathVariable Long id) {
	    Aposento aposento = aposentoService.buscarAposentoPorId(id);
	    if (aposento != null) {
	        return ResponseEntity.ok(aposento);
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}

	@GetMapping
	public ResponseEntity<List<Aposento>> buscarTodosAposentos() {
	    List<Aposento> aposentos = aposentoService.buscarTodosAposentos();
	    return ResponseEntity.ok(aposentos);
	}

	@PostMapping
	public ResponseEntity<Aposento> salvarAposento(@RequestBody Aposento aposento) {
	    Aposento salvarAposento = aposentoService.salvarAposento(aposento);
	    return ResponseEntity.status(HttpStatus.CREATED).body(salvarAposento);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Aposento> alterarAposento(@PathVariable Long id, @RequestBody Aposento aposento) {
	    Aposento atualizarAposento = aposentoService.atualizarAposento(id, aposento);
	    if (atualizarAposento != null) {
	        return ResponseEntity.ok(atualizarAposento);
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagarAposento(@PathVariable Long id) {
	    boolean apagado = aposentoService.apagarAposento(id);
	    if (apagado) {
	        return ResponseEntity.noContent().build();
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}
}
