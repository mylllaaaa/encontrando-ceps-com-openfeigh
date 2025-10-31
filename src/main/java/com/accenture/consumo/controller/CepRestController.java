package com.accenture.consumo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.consumo.interfaces.CepService;
import com.accenture.consumo.model.Endereco;
import com.accenture.consumo.service.CepServiceDB;

@RestController
public class CepRestController {

	@Autowired
	private CepService cepService;
	
	@Autowired
	private CepServiceDB cepServiceDB;

	@GetMapping("/{cep}")
	public ResponseEntity<Endereco> getCep(@PathVariable String cep) {
		Endereco endereco = cepService.buscaEnderecoPorCep(cep);
		
		if(endereco == null) {
			return ResponseEntity.notFound().build();
		} 
		else {
			cepServiceDB.inserir(cep);
			return ResponseEntity.ok().body(endereco); 
		}
	}
	
	@GetMapping("cep/all")
	public ResponseEntity<List<Endereco>>tornarEnderecos() {
		List<Endereco> lista = cepServiceDB.retornarEnderecos();
		return ResponseEntity.ok().body(lista);
	}
	
}
