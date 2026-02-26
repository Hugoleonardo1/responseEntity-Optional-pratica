package com.projetoHospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoHospedagem.entity.Hospede;
import com.projetoHospedagem.repository.HospedeRepository;

@Service
public class HospedeService {
	
	private final HospedeRepository hospedeRepository;
	
	public HospedeService (HospedeRepository hospedeRepository) {
		this.hospedeRepository = hospedeRepository;
	}
	public List <Hospede> buscarTodosHospedes() {
		return hospedeRepository.findAll();
	}
	public Hospede buscarHospedePorId(Long id) {
		Optional<Hospede> hospedeOptional = hospedeRepository.findById(id);
		return hospedeOptional.orElse(null);
	}
	public Hospede salvarHospede (Hospede hospede) {
		return hospedeRepository.save(hospede);
	}
	
	public Hospede atualizarHospede (Long id, Hospede hospede) {
		Optional <Hospede> hospedeOptional = hospedeRepository.findById(id);
		if(hospedeOptional.isPresent()) {
			hospede.setId(id);
			return hospedeRepository.save(hospede);
		}
		else {
			return (null);
		}
	}
	public boolean apagarHospede (Long id) {
		Optional <Hospede> hospedeOptional = hospedeRepository.findById(id);
		if(hospedeOptional.isPresent()) {
			hospedeRepository.deleteById(id);
			return true;
		}
		else {
			return false;
		}
		
	}

}
