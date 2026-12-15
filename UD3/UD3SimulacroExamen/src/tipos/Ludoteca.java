package tipos;

import java.util.ArrayList;
import java.util.List;

public class Ludoteca {

	private String nombre;
	private List<Videojuego> videojuegos;

	public Ludoteca(String nombre, List<Videojuego> videojuegos) {
		this.nombre = nombre;
		this.videojuegos = videojuegos;
	}

	public String getNombre() {
		return nombre;
	}

	public List<Videojuego> getVideojuegos() {
		return new ArrayList<>(videojuegos);
	}

	public Videojuego buscarVideojuegos(String codigo) {
		Videojuego cod = null;

		if (codigo != null) {
			for (Videojuego v : videojuegos) {
				if (v.getCodigo().equals(codigo)) {
					cod = v;
					break;
				}
			}
		}

		return cod;
	}

	public Boolean agregarVideojuego(Videojuego vid) {
		Boolean agregar = false;

		if (vid != null && buscarVideojuegos(vid.getCodigo()) == null) {
			agregar = videojuegos.add(vid);
			agregar = true;
		}

		return agregar;
	}

	public Integer contarVideojuegos() {
		return videojuegos.size();
	}

}
