package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Genero;
import com.example.demo.services.GeneroService;

@RestController
@RequestMapping("/api/generos")
@CrossOrigin(origins = "http://localhost:4200") 

public class GeneroController {
	
	@Autowired
	private GeneroService servicio;
	
	@GetMapping
	public ResponseEntity<List<Genero>> listarTodas() {
		List<Genero> generos = servicio.listarGeneros();
		if (generos.isEmpty()) {
			return ResponseEntity.noContent().build();
		} else {
			return ResponseEntity.ok(generos);
		}
	}
}
