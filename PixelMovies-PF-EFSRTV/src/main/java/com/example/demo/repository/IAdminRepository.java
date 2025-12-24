package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Administrador;


@Repository
public interface IAdminRepository extends JpaRepository<Administrador, Integer>{
	Administrador findByNombreUsuarioAndContrasenia(String nombreUsuario, String contrasenia);
}
