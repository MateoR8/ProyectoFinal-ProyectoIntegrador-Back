package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.models.Producto;

@Repository
public interface IProductoRepository extends JpaRepository<Producto, Integer>{

	List<Producto> findByPrecioProductoGreaterThan(double precioProducto);
}

