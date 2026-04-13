package com.examen.service;

import java.util.List;

import com.examen.entity.Revista;



public interface RevistaService {
	
	public abstract Revista insertarRevista(Revista objRevista);
	public abstract Revista actualizarRevista(Revista objRevista);
	public abstract void eliminarRevista(int idRevista);
	public abstract Revista buscaRevista(int idRevista);
	public abstract List<Revista> listaTodos();
	public abstract List<Revista> listaPorNombre(String nombre);
}
