package domotica;

public class Altavoz extends Dispositivo implements Ajustable {
	private final static int NIVEL_VOLUMEN = 5;
	private String nombreAsistente;
	private int volumen = 30;
	
	public Altavoz(String nombreComercial, String marca, double precio, String nombreAsistente) {
		super(nombreComercial, marca, precio);
		setNombreAsistente(nombreAsistente);
	}

	public String getNombreAsistente() {
		return nombreAsistente;
	}
	public void setNombreAsistente(String nombreAsistente) {
		this.nombreAsistente = nombreAsistente;
	}
	
	@Override
	public void subirNivel() throws DispositivoApagadoException{
		if (isEncendido() ) {
			if (volumen < 100) volumen+=NIVEL_VOLUMEN;
		} else {
			throw new DispositivoApagadoException();
		}
	}

	@Override
	public void bajarNivel() throws DispositivoApagadoException{
		if (isEncendido() ) {
			if (volumen > 0) volumen-=NIVEL_VOLUMEN;
		} else {
			throw new DispositivoApagadoException();
		}
	}
	
	@Override
	public int getNivel() {
		return volumen;
	}
	
	@Override
	public String toString() {
		return super.toString()+" Altavoz, nombreAsistente: "+nombreAsistente+", volumen: "+volumen;
	}
}