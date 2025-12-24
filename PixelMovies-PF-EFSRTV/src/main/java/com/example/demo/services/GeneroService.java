package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Genero;
import com.example.demo.repository.IGeneroRepository;

@Service
public class GeneroService {
	
	@Autowired
	private IGeneroRepository repo;
	
	public List<Genero> listarGeneros() {
		return repo.findAll();
	}
}