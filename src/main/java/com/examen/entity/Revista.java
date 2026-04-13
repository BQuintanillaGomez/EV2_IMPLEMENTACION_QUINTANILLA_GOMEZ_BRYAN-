package com.examen.entity;

import java.time.LocalDateTime;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="revista")
public class Revista {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idRevista;
	private String nombre;
	private String frecuencia;
	private LocalDateTime fechaCreacion;
	private LocalDateTime fechaRegistro;
	private LocalDateTime fechaActualizacion;
	private int estado;
	
	@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "idTipoRevista")
	private DataCatalogo data_Catalogo;

	@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "idPais")
	private Pais pais;

}

