package domotica;

public class Termostato extends Dispositivo implements Alerta {
	private enum modos {Auto, Manual, Pro};
	
	private double temperatura;
	private modos modo = modos.Auto;
	private boolean alerta = false;

	public Termostato(String nombreComercial, String marca, double precio, double temperatura) {
		super(nombreComercial, marca, precio);
		setTemperatura(temperatura);
	}

	public double getTemperatura() {
		return temperatura;
	}
	public void setTemperatura(double temperatura) {
		this.temperatura = temperatura;
	}
	public modos getModo() {
		return modo;
	}
	
	public void cambiarModo() {
		switch (modo) {
			case Auto -> modo = modos.Manual;
			case Manual -> modo = modos.Pro;
			case Pro -> modo = modos.Auto;
		}
	}

	@Override
	public void activarAlerta() throws DispositivoApagadoException{
		if (!isEncendido()) throw new DispositivoApagadoException();
		else if (!alerta) {
			alerta = true;
			System.out.println("Alerta activada");
		}
		else System.out.println("La alerta ya estaba activada");
	}

	@Override
	public void desactivarAlerta() throws DispositivoApagadoException{
		if (!isEncendido()) throw new DispositivoApagadoException();
		else if (alerta) {
			alerta = false;
			System.out.println("Alerta desactivada");
		}
		else System.out.println("La alerta ya estaba desactivada");
	}

	@Override
	public boolean getAlerta() {
		return alerta;
	}
	
	@Override
	public String toString() {
		return super.toString()+" Termostato, temperatura:"+temperatura+", modo: "+modo+", alerta activa?: "+alerta;
	}
	
}
