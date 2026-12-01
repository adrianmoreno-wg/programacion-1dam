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

	public Integer contarLibros() {

		for (int i = 0; i < libros.size(); i++) {
			System.out.println(i + 1 + ". " + libros.get(i));
		}

		return libros.size();
	}

	// filtrarPorPrestado
	public ArrayList<EntidadLibro> filtrar(Boolean prestado) {

		ArrayList<EntidadLibro> res = new ArrayList<>();

		for (int i = 0; i < libros.size(); i++) {
			if (libros.get(i).getPrestado().equals(prestado)) {
				res.add(libros.get(i));
			}
		}
		return res;
	}

	// obtenerMayorAntiguedad

	public EntidadLibro mayorAntiguedad() {

		EntidadLibro mayor = null;

		for (int i = 1; i < libros.size(); i++) {
			if (libros.get(i).getAntiguedad(ChronoUnit.YEARS) >= libros.get(i - 1).getAntiguedad(ChronoUnit.YEARS)
					|| libros.size() == 1) {
				mayor = libros.get(i);
			}
		}
		return mayor;
	}

	// calcularMediaPrecio

	public Double mediaPrecio() {

		Double media = 0.0;
		Double suma = 0.0;
		
		if (libros.size() > 0) {
			for (EntidadLibro libro : libros) {
				suma =+ libro.getPrecio();
			}
			media = suma / libros.size();
		}
		return media;
	}
	
	// cantidadLibrosDisponibles (disponibles para prestar)

	public Integer cantidadLibrosDisponibles() {
		
		ArrayList<EntidadLibro> librosDisponibles = new ArrayList<>();
		
		for (Integer i = 0; i < libros.size(); i++) {
			if (libros.get(i).getPrestado().equals(false)) {
			librosDisponibles.add(libros.get(i));
			}
		}
		
		return librosDisponibles.size();
	}
	
	@Override
	public String toString() {
		return "Biblioteca(nombre=" + nombre + ", libros=" + libros + ")";
	}

}
