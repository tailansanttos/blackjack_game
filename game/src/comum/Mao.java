package comum;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Mao implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private List<Carta> cartas;
	
	public Mao() {
		this.cartas = new ArrayList<Carta>();
	}
	
	public void adicionarCartas(Carta carta) {
		cartas.add(carta);
	}
	
	public int calcularPontos() {
		int total = 0;
		int ases =0;
		for(Carta carta: cartas) {
			total += carta.getPontos();
			if(carta.getValor() == Carta.Valor.AS) {
				ases++;
			}
		}
		
		while (total > 21 && ases > 0) {
			total -=10;
			ases--;
		}
		return total;
	}
	
	public boolean temBlackJack() {
		return cartas.size() == 2 && calcularPontos() == 21;
	}
	
	public boolean estourou() {
		return calcularPontos() > 21;
	}
	
	public void limpar() {
		cartas.clear();
	}
	
	public List<Carta> getCartas(){
		return cartas;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		for (Carta carta : cartas) {
			sb.append(carta.toString()).append(" ");
		}
		return sb.toString().trim();
	}

	
}
