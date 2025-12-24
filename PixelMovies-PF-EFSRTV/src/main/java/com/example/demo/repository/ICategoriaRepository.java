package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.CategoriaProducto;

@Repository
public interface ICategoriaRepository extends JpaRepository<CategoriaProducto, Integer>{

}
