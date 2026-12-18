package trineo;

import java.util.ArrayList;
import java.util.List;

import cajaRegalos.CajaRegalos;

public class Trineo {

	private String nombre;
	private List<CajaRegalos> cajas;

	// 2.a constructores y getters/setters

	public Trineo(String nombre, List<CajaRegalos> cajas) {
		super();
		this.nombre = nombre;
		this.cajas = cajas;
	}

	public String getNombre() {
		return nombre;
	}

	public List<CajaRegalos> getCajas() {
		return new ArrayList<>(cajas);
	}

	// 2.b

	public CajaRegalos buscarCaja(String codigo, Integer minimo) {
		CajaRegalos cajaEncontrada = null;

		if (codigo != null) {
			for (CajaRegalos caja : cajas) {
				if (caja.getCodigo().equals(codigo) && caja.getRegalos() >= minimo) {
					cajaEncontrada = caja;
					break;
				}
			}
		}

		return cajaEncontrada;
	}

	// 2.c

	public Boolean agregarCaja(CajaRegalos caja) {
		Boolean esAgregada = true;

		if (caja == null || buscarCaja(caja.getCodigo(), 0).equals(caja)
				|| (caja.getDestino() != "Sevilla" && caja.getDestino() != "Madrid")) {
			esAgregada = !esAgregada;
		}

		return esAgregada;
	}

	// 2.d

	public Boolean necesitaRevision(String codigo) {
		Boolean esRevision = false;
		CajaRegalos caja = buscarCaja(codigo, 0);

		if (caja != null) {
			if (caja.getRegalos().equals(0) && caja.getPorcentajeOcupacion() >= 90.) {
				esRevision = !esRevision;
			}
		}

		return esRevision;
	}

	// bloque B

	// 4.

	public Integer contarDescensos(Integer diferencia) {
		Integer contador = 0;

		for (Integer i = 0; i < cajas.size() - 1; i++) {
			for (Integer j = i; j < cajas.size(); j++) {
				if (i != j && cajas.get(i).getRegalos() - cajas.get(j).getRegalos() >= diferencia) {
					contador++;
				}
			}
		}

		return contador;
	}

	// Evito contar una pareja 2 veces haciendo que el segundo for empiece desde el
	// inicio del primer for
	// Evito comparar cajas consigo mismo dandole la condicion de i != j

	// 5.

	public Integer mayorGrupoHastaLimite(Integer limite) {
		Integer mayorRacha = 0;

		for (Integer i = 0; i < cajas.size(); i++) {
			Integer contarRegalos = 0;
			Integer racha = 0;

			for (Integer j = i; i < cajas.size(); j++) {
				if (limite <= contarRegalos) {
					contarRegalos = +cajas.get(j).getRegalos();
					racha++;
				} else {
					break;
				}
			}

			if (racha >= mayorRacha) {
				mayorRacha = i;
			}
		}

		return mayorRacha;
	}

	// 6

	public Integer sumarHuecosLibresRecursivo() {
		return sumarHuecos();
	}

	private Integer sumarHuecos() {
		throw new IllegalArgumentException("Por realizar");
	}

	// 7

	public CajaRegalos firstBalancedBox() {
		CajaRegalos balanced = null;

		if (cajas.size() > 2) {
			for (Integer i = 1; i < cajas.size() - 1; i++) {
				if (cajas.get(i - 1).getRegalos() != cajas.get(i + 1).getRegalos()) {
					Integer previous = cajas.get(i - 1).getRegalos();
					Integer next = cajas.get(i + 1).getRegalos();

					if (previous + next / 2 == cajas.get(i).getRegalos()) {
						balanced = cajas.get(i);
						break;
					}
				}
			}
		}
		
		return balanced;
	}
}
