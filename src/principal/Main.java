package principal;

import java.util.Arrays;

import domotica.Dispositivo;
import domotica.DispositivoApagadoException;
import domotica.Altavoz;
import domotica.Luz;
import domotica.Termostato;
import domotica.Camara;

public class Main {

	public static void main(String[] args) {
		Dispositivo[] dispositivos = new Dispositivo[] {
			new Altavoz("BLutu", "Juancios", 38.99, "Alexa"),
			new Luz("Ledsis", "Iluminasao", 16.99, "Rosa"),
			new Termostato("Sersius", "Frioleros", 45.10, 25.10),
			new Camara("Grabasaos", "Securite", 60.00, 1080)
		};
		Arrays.sort(dispositivos);
		System.out.println(Arrays.deepToString(dispositivos));
		
		for (int i = 0; i < dispositivos.length; i++) {
			if (dispositivos[i] instanceof Altavoz) metodoAltavoz(dispositivos[i]);
			else if (dispositivos[i] instanceof Luz) metodoLuz(dispositivos[i]);
			else if (dispositivos[i] instanceof Termostato) metodoTermostato(dispositivos[i]);
			else if (dispositivos[i] instanceof Camara) metodoCamara(dispositivos[i]);
		}
	}
	
	public static void metodoAltavoz(Object objeto) {
		Altavoz altavoz = (Altavoz) objeto;
		altavoz.encender();
		try {
			altavoz.subirNivel();
			altavoz.subirNivel();
		} catch (DispositivoApagadoException e) {
			System.out.println(e);
		}
		System.out.println(altavoz.getNombreAsistente());
	}
	
	public static void metodoLuz(Object objeto) {
		Luz luz = (Luz) objeto;
		luz.encender();
		try {
			luz.subirNivel();
		} catch (DispositivoApagadoException e) {
			System.out.println(e);
		}
		luz.setColor("Morado");
	}
	
	public static void metodoTermostato(Object objeto) {
		Termostato termostato = (Termostato) objeto;
		termostato.encender();
		termostato.cambiarModo();
		try {
			termostato.activarAlerta();
		} catch (DispositivoApagadoException e) {
			System.out.println(e);
		}
	}
	
	public static void metodoCamara(Object objeto) {
		Camara camara = (Camara) objeto;
		camara.encender();
		try {
			camara.iniciarGrabacion();
			camara.activarAlerta();
		} catch (DispositivoApagadoException e) {
			System.out.println(e);
		}
	}

}
