package com.examen.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examen.entity.Revista;



public interface RevistaRepository extends JpaRepository<Revista, Integer>  {
	public List<Revista> findByNombreContaining(String nombre);

}
