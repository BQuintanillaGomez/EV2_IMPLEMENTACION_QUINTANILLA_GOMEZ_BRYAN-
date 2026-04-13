package com.examen.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


import com.examen.entity.Revista;
import com.examen.service.RevistaService;


@RestController
@RequestMapping("/rest/revista")

public class RevistaController {
	@Autowired
	private RevistaService revistaService;
	
	@PostMapping
	@ResponseBody
	public ResponseEntity<?> insertarRevista(@RequestBody Revista objRevista){
		HashMap<String, Object> salida = new HashMap<>();
		objRevista.setIdRevista(0);
		objRevista.setFechaActualizacion(LocalDateTime.now());
		objRevista.setFechaRegistro(LocalDateTime.now());
		objRevista.setEstado(1);
		Revista objSalida = revistaService.insertarRevista(objRevista);
		salida.put("mensaje", "Revista registrado");
		salida.put("data", objSalida);
		return ResponseEntity.ok(salida);
	}
	
	@PutMapping
	@ResponseBody
	public ResponseEntity<?> actualizarRevista(@RequestBody Revista objRevista){
		HashMap<String, Object> salida = new HashMap<>();
		objRevista.setFechaActualizacion(LocalDateTime.now());
		Revista objSalida = revistaService.insertarRevista(objRevista);
		salida.put("mensaje", "Revista actualizado");
	    salida.put("data", objSalida);
		return ResponseEntity.ok(salida);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> eliminarRevista(@PathVariable int id){
		HashMap<String, Object> salida = new HashMap<>();
        revistaService.eliminarRevista(id);
        salida.put("mensaje", "Revista eliminado");
		return ResponseEntity.ok(salida);
	}
	
	@GetMapping
	public List<Revista> listaTodos() {
		return revistaService.listaTodos();
	}
	
	@GetMapping("/listaPorNombre/{filtro}")
	public List<Revista> listaPorNombre(@PathVariable String filtro) {
		return revistaService.listaPorNombre(filtro);
	}

}
