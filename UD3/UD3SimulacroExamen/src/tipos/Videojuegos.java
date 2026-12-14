package tipos;

import java.util.Objects;

public class Videojuegos {

	// atributos
	
	private String codigo;
	private String titulo;
	private Integer minutosJugados;
	private Boolean completado;
	
	// constructores
	
	public Videojuegos(String codigo, String titulo, Integer minutosJugados, Boolean completado) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.minutosJugados = minutosJugados;
		this.completado = completado;
	}
	
	public Videojuegos(String codigo, String titulo) {
		this(codigo, titulo, minutosJugados = 0, completado = false );
	}
	
	// getters y setters
	
	public String getCodigo() {
		return codigo;
	}
	
	public String getTitulo() {
		return titulo;
	}
	
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	public Integer getMinutosJugados() {
		return minutosJugados;
	}
	
	public Boolean getCompletado() {
		return completado;
	}
	
	public Double getHorasJugadas() {
		return Math.ceil((minutosJugados / 60) * 100) / 100;
	}
	
	public void jugar(Integer minutosJugados) {
		if (minutosJugados >= 0 && completado == false) {
			this.minutosJugados += minutosJugados;
		}
	}
	
	public void completar() {
		this.completado = true;
	}
	
	// override (alt + shift + s)

	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}

	@Override
	public String toString() {
		return "Videojuegos [codigo=" + codigo + ", titulo=" + titulo + ", minutosJugados=" + minutosJugados
				+ ", completado=" + completado + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Videojuegos other = (Videojuegos) obj;
		return Objects.equals(codigo, other.codigo);
	}
	
}
