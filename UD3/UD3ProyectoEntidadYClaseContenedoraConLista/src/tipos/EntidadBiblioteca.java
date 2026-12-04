package tipos;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class EntidadBiblioteca {

	private final String nombre;
	private final List<EntidadLibro> libros;

	public EntidadBiblioteca(String nombre) {
		this.nombre = nombre;
		libros = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	public List<EntidadLibro> getLibros() {
		return new ArrayList<>(libros);
	}

	public Boolean agregar(EntidadLibro libro) {

		if (libro == null || libros.contains(libro)) {
			return false;
		}

		libros.add(libro);
		return true;
	}

	public EntidadLibro buscar(String isbn) {

		for (EntidadLibro libro : libros) {
			if (libro.getISBN().equals(isbn)) {
				return libro;
			}
		}

		return null;
	}

	public EntidadLibro eliminar(String isbn) {

		EntidadLibro libro = buscar(isbn);
		libros.remove(libro);
		return libro;
	}

	public Integer contar() {
		return libros.size();
	}

	public void mostrar() {
		for (int i = 0; i < libros.size(); i++) {
			System.out.println(i + 1 + ". " + libros.get(i));
		}
	}

	public List<EntidadLibro> filtrarPorPrestado(Boolean prestado) {
		ArrayList<EntidadLibro> prestados = new ArrayList<>();

		for (EntidadLibro libro : libros) {
			if (libro.getPrestado() == prestado) {
				prestados.add(libro);
			}
		}

		return prestados;
	}

	public EntidadLibro obtenerMayorAntiguedad() {

		EntidadLibro res = null;

		for (EntidadLibro libro : libros) {
			if (res == null || libro.getFechaPublicacion().isBefore(res.getFechaPublicacion())) {
				res = libro;
			}
		}

		return res;
	}

	public Double calcularMediaPrecio() {

		Double sum = 0.;

		for (EntidadLibro libro : libros) {
			sum += libro.getPrecio();
		}

		double res = sum / libros.size();
		return Math.round(res * 100) / 100.;
	}

	public Integer cantidadLibrosDisponibles() {
		return filtrarPorPrestado(false).size();
	}

	public Integer paginasTotales() {

		Integer numPaginas = 0;

		for (EntidadLibro libro : libros) {
			numPaginas += libro.getNumPaginas();
		}

		return numPaginas;
	}

	public EntidadLibro buscarPorTitulo(String titulo) {

		for (EntidadLibro libro : libros) {
			if (libro.getTitulo().equals(titulo)) {
				return libro;
			}
		}

		return null;
	}

	public void alejandria() {
		for (EntidadLibro libro : getLibros()) {
			eliminar(libro.getISBN());
		}
	}

	// 12.5. Ejercicios propuestos

	// 1.

	public Mantenimiento clasificarMantenimiento(String isbn) {
		for (EntidadLibro libro : libros) {
			if (isbn == libro.getISBN()) {
				if (libro.getAntiguedad(ChronoUnit.YEARS) < 3) {
					return Mantenimiento.NO;
				} else if (libro.getAntiguedad(ChronoUnit.YEARS) < 6) {
					return Mantenimiento.NORMAL;
				} else {
					return Mantenimiento.URGENTE;
				}
			}
		}
		return Mantenimiento.NO_ENCONTRADO;
	}
	
	// 2. 
	
	public void imprimirGraficoCostes(int eurosPorAsterisco) {
		for (EntidadLibro libro : libros) {
			System.out.println(libro.getTitulo());
			for (Integer i = 0; i < libro.getPrecio() / eurosPorAsterisco; i++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

	// 3.
	
	public EntidadLibro primeroPendienteRevision(Integer intervalo, Integer margen) {
		ArrayList<Integer> intervalos = new ArrayList<>();
		Integer x = intervalo;
		
		for (Integer i = 0; i <= libros.size(); i++) {
			x *= intervalo;
		}
		
		for (EntidadLibro libro : libros) {
			for (Integer i = 0; i <= intervalos.size(); i++) {
				if (intervalo >= intervalos.get(i) || intervalo <= intervalos.get(i+1)) {
					if (i >= (i+1)-margen || i <= i+1) {
						return libro;
					}
				}
			}
		}
		return null;
	}
	
	@Override
	public String toString() {
		return "Biblioteca(nombre=" + nombre + ", cantidad de libros=" + libros.size() + ")";
	}

}
