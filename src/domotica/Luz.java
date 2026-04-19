package domotica;

public class Luz extends Dispositivo implements Ajustable {
	private final static int NIVEL_BRILLO = 10;
	private String color;
	private int brillo = 50;
	
	public Luz(String nombreComercial, String marca, double precio, String color) {
		super(nombreComercial, marca, precio);
		setColor(color);
	}

	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	
	@Override
	public void subirNivel() throws DispositivoApagadoException{
		if (isEncendido() ) {
			if (brillo < 100) brillo+=NIVEL_BRILLO;
		} else {
			throw new DispositivoApagadoException();
		}
	}

	@Override
	public void bajarNivel() throws DispositivoApagadoException{
		if (isEncendido() ) {
			if (brillo > 0) brillo-=NIVEL_BRILLO;
		} else {
			throw new DispositivoApagadoException();
		}
	}
	
	@Override
	public int getNivel() {
		return brillo;
	}
	
	@Override
	public String toString() {
		return super.toString()+" Luz, color: "+color+", brillo: "+brillo;
	}
}

