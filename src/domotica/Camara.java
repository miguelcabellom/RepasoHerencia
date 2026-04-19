package domotica;

public class Camara extends Dispositivo implements Alerta {
	private int resolucion;
	private boolean grabando = false;
	private boolean alerta = false;

	public Camara(String nombreComercial, String marca, double precio, int resolucion) {
		super(nombreComercial, marca, precio);
		setResolucion(resolucion);
	}
	
	public int getResolucion() {
		return resolucion;
	}
	public void setResolucion(int resolucion) {
		this.resolucion = resolucion;
	}
	public boolean isGrabando() {
		return grabando;
	}
	
	public void iniciarGrabacion() throws DispositivoApagadoException{
		if (!isEncendido()) throw new DispositivoApagadoException();
		else if (!grabando) {
			grabando = true;
			System.out.println("Iniciando grabacion");
		}
		else System.out.println("La camara ya estaba grabando!");
	}
	
	public void detenerGrabacion() throws DispositivoApagadoException{
		if (!isEncendido()) throw new DispositivoApagadoException();
		else if (grabando) {
			grabando = false;
			System.out.println("Deteniendo grabacion");
		}
		else System.out.println("La camara no estaba grabando!");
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
		return super.toString()+" Camara, resolucion:"+resolucion+", grabando?: "+grabando+", alerta activa?: "+alerta;
	}
	
}
