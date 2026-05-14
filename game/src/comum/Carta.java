package comum;

import java.io.Serializable;

public class Carta implements Serializable{
	private static final long serialVersionUID = 1L;
	private final Naipe naipe;
	private final Valor valor;
	

	public Carta(Naipe naipe, Valor valor) {
		super();
		this.naipe = naipe;
		this.valor = valor;
	}
	
	


	@Override
	public String toString() {
		return valor.getSimbolo() + naipe.getSimbolo();
	}




	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	public Naipe getNaipe() {
		return naipe;
	}


	public Valor getValor() {
		return valor;
	}
	
	public int getPontos() {
		return valor.getValor();
	}




	public enum Valor {
		AS ("A", 11),
		DOIS ("2", 2),
		TRES ("3", 3),
		QUATRO ("4", 4),
		CINCO ("5", 5),
		SEIS ("6", 6),
		SETE ("7", 7),
		OITO ("8", 8),
		NOVE ("9", 9),
		DEZ ("10", 10),
		VALETE ("J", 10),
		DAMA ("Q", 10),
		REI ("K", 10);
		
		private final String simbolo;
		private final int valor;
		Valor(String simbolo, int valor){
			this.simbolo = simbolo;
			this.valor = valor;
		}
		
		public String getSimbolo() {
			return simbolo;
		}
	
		public int getValor() {
			return valor;
		}
	}
	
	
	public enum Naipe{
		COPAS ("♥"),
		OUROS ("♦"),
		PAUS ("♣"),
		ESPADAS ("♠");
		
		private String simbolo;
		Naipe (String simbolo){
			this.simbolo = simbolo;
		}
		
		public String getSimbolo() {
			return simbolo;
		}
	}


}
