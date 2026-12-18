package cajaRegalos;

import java.util.Objects;

public class CajaRegalos {

	private final String codigo;
	private String destino;
	private final Integer capacidad;
	private Integer regalos;
	
	// 1.a constructores
	
	public CajaRegalos(String codigo, String destino, Integer capacidad, Integer regalos) {
		super();
		this.codigo = codigo;
		this.destino = destino;
		this.capacidad = capacidad;
		this.regalos = regalos;
	}
	
	public CajaRegalos(String codigo, String destino, Integer capacidad) {
		this(codigo, destino, capacidad, 0);
	}

	// 1.b getters/setters
	
	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public Integer getRegalos() {
		return regalos;
	}

	public String getCodigo() {
		return codigo;
	}

	public Integer getCapacidad() {
		return capacidad;
	}
	
	// 1.c metodos
	
	public Boolean meterRegalos(Integer cantidad) {
		Boolean sonMetidos = false;
		
		if (cantidad > 0 && capacidad >= cantidad) {
			sonMetidos = !sonMetidos;
		}
		
		return sonMetidos; 
	}
	
	public Boolean sacarRegalos(Integer cantidad) {
		Boolean sonSacados = false;
		
		if (cantidad > 0 && regalos >= cantidad) {
			sonSacados = !sonSacados;
		}
		
		return sonSacados;
	}

	public Double getPorcentajeOcupacion() {
		return (Double) Math.ceil((regalos / capacidad) * 1000) / 10;
	}
	
	// 1.d @Override

	@Override
	public String toString() {
		return "CajaRegalos [codigo=" + codigo + ", destino=" + destino + ", capacidad=" + capacidad + ", regalos="
				+ regalos + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigo, regalos);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CajaRegalos other = (CajaRegalos) obj;
		return Objects.equals(codigo, other.codigo) && Objects.equals(regalos, other.regalos);
	}
	
}
