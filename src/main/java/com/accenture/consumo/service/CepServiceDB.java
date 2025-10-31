package com.accenture.consumo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.accenture.consumo.interfaces.CepService;
import com.accenture.consumo.model.Endereco;
import com.accenture.consumo.repository.CepRepository;

@Service
public class CepServiceDB {
	
    @Autowired
	private CepService cepService;

	@Autowired
	private CepRepository rep;
	
	public List<Endereco> retornarEnderecos(){
		List<Endereco> lista = new ArrayList<>();
		rep.findAll().forEach(e -> lista.add(e));
		return lista;
	}
		
	public void inserir(String e) {
		Endereco endereco = cepService.buscaEnderecoPorCep(e);
        if (endereco != null) {
            rep.save(endereco);
        }
		rep.save(endereco);
	}
}
