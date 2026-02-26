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

import com.projetoHospedagem.entity.Hospede;
import com.projetoHospedagem.service.HospedeService;

public class HospedeController {

	private final HospedeService hospedeService;

	public HospedeController(HospedeService hospedeService) {
	    this.hospedeService = hospedeService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Hospede> buscarHospedePorId(@PathVariable Long id) {
	    Hospede hospede = hospedeService.buscarHospedePorId(id);
	    if (hospede != null) {
	        return ResponseEntity.ok(hospede);
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}

	@GetMapping
	public ResponseEntity<List<Hospede>> buscarTodosHospedes() {
	    List<Hospede> hospedes = hospedeService.buscarTodosHospedes();
	    return ResponseEntity.ok(hospedes);
	}

	@PostMapping
	public ResponseEntity<Hospede> salvarHospede(@RequestBody Hospede hospede) {
	    Hospede salvarHospede = hospedeService.salvarHospede(hospede);
	    return ResponseEntity.status(HttpStatus.CREATED).body(salvarHospede);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Hospede> alterarHospede(@PathVariable Long id, @RequestBody Hospede hospede) {
	    Hospede atualizarHospede = hospedeService.atualizarHospede(id, hospede);
	    if (atualizarHospede != null) {
	        return ResponseEntity.ok(atualizarHospede);
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagarHospede(@PathVariable Long id) {
	    boolean apagado = hospedeService.apagarHospede(id);
	    if (apagado) {
	        return ResponseEntity.noContent().build();
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}
}
