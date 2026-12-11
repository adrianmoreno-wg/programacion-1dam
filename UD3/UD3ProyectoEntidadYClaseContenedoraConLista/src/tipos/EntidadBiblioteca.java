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
		
	 EntidadLibro libroRevision = null;
	 
	 for (EntidadLibro libro : libros) {
		 Integer pagFaltantes = intervalo - libro.getNumPaginas()%intervalo;
		 if (margen <= pagFaltantes) {
			 libro = libroRevision;
			 break;
		 }
	 }
	 return libroRevision;
	}
	
	// 4
	
	public Double getCosteTotalRecursivo() {
		return sumarCostes(0);
	}
	
	private Double sumarCostes(Integer indice) {
		if (indice >= libros.size()) {
			return 0.;
		}
		
		Double res = libros.get(indice).getPrecio() + sumarCostes(indice + 1);
		return res;
	}
	
	// 5
	
	public Integer primeraVentanaObjetivo(Integer longitud, Double objetivo) {
		 
		Integer total = -1;
		
		for (Integer i = 0; i <= libros.size() - longitud ; i++) {
			for (Integer j = 0; j < longitud; j++) {
				Double suma =+ libros.get(j).getPrecio();
				if (suma >= objetivo) {
					total = i;
					break;
				}
			}
			
			if (total != -1) {
				break;
			}
		}
		
		return total;
	}
	
	// 6
	
	public Boolean alternatesRepairCost(Double threshold) {
		
		Boolean itAlternates = true;
		
		if (itAlternates == false) {
			return false;
		} else {
			for (Integer i = 1; i < getLibros().size(); i++) {
				Double backOne = getLibros().get(i-1).getPrecio();
				Double actual = getLibros().get(i).getPrecio();
				
				if ((backOne < threshold && actual >= threshold) 
						|| (backOne >= threshold) && (actual < threshold)) {
					
				}
			}
		}
		
		return true;
	}
	
	// Ejercicio bien cabron
	
	public List<EntidadLibro> dosLibrosConMinimoPaginas(Integer minimo) {
		
		List<EntidadLibro> dosLibros = new ArrayList<>();
		
		for (EntidadLibro libro1 : libros) {
			for (EntidadLibro libro2 : libros) {
				if (libro1.getNumPaginas() + libro2.getNumPaginas() >= minimo
						&& libro1 != libro2) {
					dosLibros.add(libro1);
					dosLibros.add(libro2);
					break;
				}				
			}
		}
		
		return dosLibros;
	}
	
	@Override
	public String toString() {
		return "Biblioteca(nombre=" + nombre + ", cantidad de libros=" + libros.size() + ")";
	}

}
