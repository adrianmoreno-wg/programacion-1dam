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

//// 4
//public Integer contarParejas(Integer objetivo) {
//
//    Integer parejas = 0;
//
//    // evitar contar 2 veces la misma pareja:
//    // contando en un recorrido triangular, se evitan las combinaciones repetidas
//
//    // impedir que un videojuego forme pareja consigo mismo:
//    // el bucle j llega hasta como maximo hasta i - 1
//
//    for (int i = 0; i < videojuegos.size(); i++) {
//        for (int j = 0; j < i; j++) {
//            Integer suma = videojuegos.get(i).getMinutosJugados() + videojuegos.get(j).getMinutosJugados();
//            if (suma.equals(objetivo)) {
//                parejas++;
//            }
//        }
//    }
//
//    return parejas;
//}
//
//// 5
//public Integer mayorRachaCreciente() {
//
//    Integer max = 0;
//    Integer count = 0;
//
//    for (int i = 0; i < videojuegos.size(); i++) {
//
//        if (i == 0) {
//            count++;
//            continue;
//        }
//
//        Integer curr = videojuegos.get(i).getMinutosJugados();
//        Integer prev = videojuegos.get(i - 1).getMinutosJugados();
//        count = prev < curr ? count + 1 : 1;
//        max = Math.max(max, count);
//    }
//
//    return max;
//}
//
//// 6
//public Integer contarCompletadosRecursivo() {
//    return contarCompletadosRecursivo(videojuegos.size() - 1);
//}
//
//private Integer contarCompletadosRecursivo(Integer i) {
//
//    Integer complete = 0;
//    
//    // lista vacia
//    if (videojuegos.size() == 0) {
//        complete = 0;
//
//    } else {
//        // i = 0
//        complete = videojuegos.get(i).getCompletado() ? 1 : 0;
//        
//        // i > 0
//        if (!i.equals(0)) {
//            complete += contarCompletadosRecursivo(i - 1);
//        }
//    }
//
//    return complete;
//
//    // if (videojuegos.size() == 0) {
//    //     return 0;
//    // }
//
//    // int completado = videojuegos.get(i).getCompletado() ? 1 : 0;
//    // if (i == 0) {
//    //     return completado;
//    // }
//    // return completado + contarCompletadosRecursivo(i - 1);
//}
//
//// 7
//public Videojuego firstLocalMaximum() {
//
//    Videojuego res = null;
//
//    for (int i = 1; i < videojuegos.size() - 1; i++) {
//        Integer prev = videojuegos.get(i - 1).getMinutosJugados();
//        Integer curr = videojuegos.get(i).getMinutosJugados();
//        Integer next = videojuegos.get(i + 1).getMinutosJugados();
//
//        if (prev < curr && next < curr) {
//            res = videojuegos.get(i);
//            break;
//        }
//    }
//
//    return res;
//} 
//}
