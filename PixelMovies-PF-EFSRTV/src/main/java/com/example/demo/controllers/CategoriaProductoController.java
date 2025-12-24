package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.CategoriaProducto;
import com.example.demo.services.CategoriaProductoService;

@RestController
@RequestMapping("/api/categorias")
@CrossOrigin(origins = "http://localhost:4200") 

public class CategoriaProductoController {
	
	@Autowired
	private CategoriaProductoService servicio;
	
	@GetMapping
	public ResponseEntity<List<CategoriaProducto>> listarTodas() {
		List<CategoriaProducto> categorias = servicio.listarCategorias();
		if (categorias.isEmpty()) {
			return ResponseEntity.noContent().build();
		} else {
			return ResponseEntity.ok(categorias);
		}
	}

}
