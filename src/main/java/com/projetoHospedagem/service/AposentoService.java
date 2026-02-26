package com.projetoHospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoHospedagem.entity.Aposento;
import com.projetoHospedagem.repository.AposentoRepository;

@Service
public class AposentoService {
	
	private final AposentoRepository aposentoRepository;
	
	public AposentoService (AposentoRepository aposentoRepository) {
		this.aposentoRepository = aposentoRepository;
	}
	
	public List <Aposento> buscarTodosAposentos() {
		return aposentoRepository.findAll();
	}
	
	public Aposento buscarAposentoPorId(Long id) {
		Optional <Aposento> aposentoOptional = aposentoRepository.findById(id);
		return aposentoOptional.orElse(null);
	}
	
	public Aposento salvarAposento(Aposento aposento) {
		return aposentoRepository.save(aposento);
	}
	
	public Aposento atualizarAposento(Long id, Aposento aposento) {
		Optional <Aposento> aposentoOptional = aposentoRepository.findById(id);
		if(aposentoOptional.isPresent()) {
			aposento.setId(id);
			return aposentoRepository.save(aposento);
		}
		else {
			return null;
		}
	}
	public boolean apagarAposento(Long id) {
		Optional <Aposento> aposentoOptional = aposentoRepository.findById(id);
		if(aposentoOptional.isPresent()) {
			aposentoRepository.deleteById(id);
			return true;
		}
			return false;
		}
	}