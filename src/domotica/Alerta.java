package domotica;

public interface Alerta {
	public void activarAlerta() throws DispositivoApagadoException;
	public void desactivarAlerta() throws DispositivoApagadoException;
	public boolean getAlerta();
}
