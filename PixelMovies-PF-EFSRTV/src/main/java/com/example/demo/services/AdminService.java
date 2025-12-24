package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Administrador;
import com.example.demo.repository.IAdminRepository;

@Service
public class AdminService {

	@Autowired
	private IAdminRepository adminRepo;
	
	public Administrador obtenerAdministrador(String nombreUsuario, String contrasenia) {
		return adminRepo.findByNombreUsuarioAndContrasenia(nombreUsuario, contrasenia);
	}

	public Administrador agregarAdmin(Administrador administrador) {
		return adminRepo.save(administrador);
	}
	
}

