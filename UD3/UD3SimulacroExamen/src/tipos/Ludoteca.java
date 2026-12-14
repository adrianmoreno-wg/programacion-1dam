package tipos;

import java.util.ArrayList;
import java.util.List;

public class Ludoteca {

	private String nombre;
	private List<Videojuegos> videojuegos;
	
	public Ludoteca(String nombre, List<Videojuegos> videojuegos) {
		this.nombre = nombre;
		this.videojuegos = videojuegos;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public List<Videojuegos> getVideojuegos() {
		return new ArrayList<>(videojuegos);
	}
	
	public String buscarVideojuegos(String codigo) {
		String cod = null;
		
		for (Videojuegos v : videojuegos) {
			if (v.equals(null)) {
				break;
			} else if (v.getCodigo().equals(codigo)) {
				cod = codigo;
				break;
			}
		}
		
		return cod;
	}
	
	public Boolean agregarVideojuego(Videojuegos vid) { 
		if (vid.equals(null)) {
			return false;
		} else {
			videojuegos.add(vid);
			return true;
		}
	}
	
	public Integer contarVideojuegos() {
		return videojuegos.size();
	}
	
}
