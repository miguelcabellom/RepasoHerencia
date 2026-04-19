package domotica;

public class Dispositivo implements Comparable{
	protected String nombreComercial;
	protected String marca;
	protected double precio;
	protected boolean encendido = false;
	
	protected Dispositivo(String nombreComercial, String marca, double precio) {
		setNombreComercial(nombreComercial);
		setMarca(marca);
		setPrecio(precio);
	}

	public String getNombreComercial() {
		return nombreComercial;
	}
	public void setNombreComercial(String nombreComercial) {
		this.nombreComercial = nombreComercial;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	public boolean isEncendido() {
		return encendido;
	}
	
	public void encender() {
		if (isEncendido()) {
			System.out.println("Ya estaba encendido!");
		} else {
			encendido = true;
			System.out.println("Encendiendo");
		}
	}

	public void apagar() {
		if (!isEncendido()) {
			System.out.println("Ya estaba apagado!");
		} else {
			encendido = false;
			System.out.println("Apagando");
		}
	}
	
	@Override
	public String toString() {
		return "Dispositivo, nombre: "+nombreComercial+", marca: "+marca+", precio: "+precio+", está encendido?: "+encendido;
	}
	
	@Override
	public boolean equals(Object obj) {
		boolean iguales = false;
		Dispositivo otroDispositivo = (Dispositivo) obj;
		if (nombreComercial.equals(otroDispositivo.nombreComercial) && marca.equals(otroDispositivo.marca)) iguales = true;
		return iguales;
	}
	
	@Override
	public int compareTo(Object obj) {
		int res = 0;
		Dispositivo otroDispositivo = (Dispositivo) obj;
		if (precio < otroDispositivo.precio) res = -1;
		else if (precio > otroDispositivo.precio) res = 1;
		return res;
	}
	
}
