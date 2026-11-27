package tipos;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class EntidadLibro {

	// atributos
	
	private final Integer ID;
	private final String titulo;
	private final Integer numPaginas;
	private final LocalDate fechaPublicacion;
	private Boolean prestado;
	private Double precio;
	
	// constructor
	public EntidadLibro(Integer id, String titulo, Integer numPaginas, LocalDate fechaPublicacion) {
		this.ID = id;
		this.titulo = titulo;
		this.numPaginas = numPaginas;
		this.fechaPublicacion = fechaPublicacion;
		this.prestado = false;
		this.precio = precio;
	}
	
	// getters y setters
	public Integer getID() {
		return ID;
	}
	
	public String getTitulo() {
		return titulo;
	}
	
	public Integer getNumPaginas() {
		return numPaginas;
	}
	
	public LocalDate getFechaPublicacion() {
		return fechaPublicacion;
	}
	
	public Boolean getPrestado() {
		return prestado;
	}
	
	public void setPrestado(Boolean prestado) {
		this.prestado = prestado; 
	}
	
	public Double getPrecio() {
		return precio;
	}
	
	public void setPrecio(Double precio) {
		this.precio = precio;
	}
	
	public Integer getAntiguedad() {
		return (int) fechaPublicacion.until(LocalDate.now(), ChronoUnit.YEARS);
	}
	
	// to String
	@Override
	public String toString() {
		return "[ID: " + ID + "]\n[Titulo: " + titulo + "]\n[Numero de paginas: " + numPaginas + "]\n[Fecha de publicacion: " + fechaPublicacion + "]";
	}
		
	}
