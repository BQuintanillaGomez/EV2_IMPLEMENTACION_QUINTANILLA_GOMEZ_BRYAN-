package com.examen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examen.entity.Revista;
import com.examen.repository.RevistaRepository;

@Service
public class RevistaServicelmpl implements RevistaService{
	@Autowired
	private RevistaRepository revistaRepository;

	@Override
	public Revista insertarRevista(Revista objRevista) {
		return revistaRepository.save(objRevista);
	}

	@Override
	public Revista actualizarRevista(Revista objRevista) {
		return revistaRepository.save(objRevista);
	}

	@Override
	public void eliminarRevista(int idRevista) {
		revistaRepository.deleteById(idRevista);
	}

	@Override
	public Revista buscaRevista(int idRevista) {
		return revistaRepository.findById(idRevista).orElse(null);
	}

	@Override
	public List<Revista> listaTodos() {
		return revistaRepository.findAll();
	}

	@Override
	public List<Revista> listaPorNombre(String nombre) {
		return revistaRepository.findByNombreContaining(nombre);
	}

	

}
