package comum;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Baralho {
	private List<Carta> cartas;
	
	public Baralho() {
		this.cartas = new ArrayList<Carta>();
		inicializar();
	}
	
	private void inicializar() {
		cartas.clear();
		for (Carta.Naipe naipe: Carta.Naipe.values()) {
			for(Carta.Valor valor: Carta.Valor.values()) {
				cartas.add(new Carta(naipe, valor));
			}
		}
		Collections.shuffle(cartas);
	}
	
	public Carta comprarCarta() {
		if(cartas.isEmpty()) inicializar();
		return cartas.remove(0);
	}
	
	public void resetar() {
		inicializar();
	}
	
	public int totalCartas() {
		return cartas.size();	
		}

}
