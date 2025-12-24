package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.CategoriaProducto;
import com.example.demo.repository.ICategoriaRepository;

@Service
public class CategoriaProductoService {
	
	@Autowired
	private ICategoriaRepository repo;
	
	public List<CategoriaProducto> listarCategorias() {
		return repo.findAll();
	}	
}