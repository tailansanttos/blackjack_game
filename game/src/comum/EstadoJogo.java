package comum;

import java.io.Serializable;
import java.util.List;

public class EstadoJogo implements Serializable{
	private static final long serialVersionUID = 1L;
	private Fase fase;
	private List<Carta> maoJogador1;
	private List<Carta> maoJogador2;
	private List<Carta> maoDealer;
	private boolean dealerEscondido;
	
	private int pontosJ1;
	private int pontosJ2;
	private int pontosDealer;
	
	private String nomeJ1;
	private String nomeJ2;
	private int saldoJ1;
	private int saldoJ2;
	private int apostaJ1;
	private int apostaJ2;
	
	private boolean jogador1Pronto;
	private boolean jogador2Pronto;
	
	private Resultado resultadoJ1;
	private Resultado resultadoJ2;
	
	private String mensagemJ1;
	private String mensagemJ2;
	private String mensagemGeral;
	
	
	public EstadoJogo() {
		this.fase = Fase.AGUARDANDO;
		this.dealerEscondido = true;
		this.resultadoJ1 = Resultado.EM_JOGO;
		this.resultadoJ2 = Resultado.EM_JOGO;
		this.mensagemJ1 = "";
		this.mensagemJ2 = "";
		this.jogador1Pronto = false;
		this.jogador2Pronto = false;
	}
	
	
	
	public Fase getFase() {
		return fase;
	}

	public void setFase(Fase fase) {
		this.fase = fase;
	}

	public List<Carta> getMaoJogador1() {
		return maoJogador1;
	}

	public void setMaoJogador1(List<Carta> maoJogador1) {
		this.maoJogador1 = maoJogador1;
	}

	public List<Carta> getMaoJogador2() {
		return maoJogador2;
	}

	public void setMaoJogador2(List<Carta> maoJogador2) {
		this.maoJogador2 = maoJogador2;
	}

	public List<Carta> getMaoDealer() {
		return maoDealer;
	}

	public void setMaoDealer(List<Carta> maoDealer) {
		this.maoDealer = maoDealer;
	}

	public boolean isDealerEscondido() {
		return dealerEscondido;
	}

	public void setDealerEscondido(boolean dealerEscondido) {
		this.dealerEscondido = dealerEscondido;
	}

	public int getPontosJ1() {
		return pontosJ1;
	}

	public void setPontosJ1(int pontosJ1) {
		this.pontosJ1 = pontosJ1;
	}

	public int getPontosJ2() {
		return pontosJ2;
	}

	public void setPontosJ2(int pontosJ2) {
		this.pontosJ2 = pontosJ2;
	}

	public int getPontosDealer() {
		return pontosDealer;
	}

	public void setPontosDealer(int pontosDealer) {
		this.pontosDealer = pontosDealer;
	}

	public String getNomeJ1() {
		return nomeJ1;
	}

	public void setNomeJ1(String nomeJ1) {
		this.nomeJ1 = nomeJ1;
	}

	public String getNomeJ2() {
		return nomeJ2;
	}

	public void setNomeJ2(String nomeJ2) {
		this.nomeJ2 = nomeJ2;
	}

	public int getSaldoJ1() {
		return saldoJ1;
	}

	public void setSaldoJ1(int saldoJ1) {
		this.saldoJ1 = saldoJ1;
	}

	public int getSaldoJ2() {
		return saldoJ2;
	}

	public void setSaldoJ2(int saldoJ2) {
		this.saldoJ2 = saldoJ2;
	}

	public int getApostaJ1() {
		return apostaJ1;
	}

	public void setApostaJ1(int apostaJ1) {
		this.apostaJ1 = apostaJ1;
	}

	public int getApostaJ2() {
		return apostaJ2;
	}

	public void setApostaJ2(int apostaJ2) {
		this.apostaJ2 = apostaJ2;
	}

	public boolean isJogador1Pronto() {
		return jogador1Pronto;
	}

	public void setJogador1Pronto(boolean jogador1Pronto) {
		this.jogador1Pronto = jogador1Pronto;
	}

	public boolean isJogador2Pronto() {
		return jogador2Pronto;
	}

	public void setJogador2Pronto(boolean jogador2Pronto) {
		this.jogador2Pronto = jogador2Pronto;
	}

	public Resultado getResultadoJ1() {
		return resultadoJ1;
	}

	public void setResultadoJ1(Resultado resultadoJ1) {
		this.resultadoJ1 = resultadoJ1;
	}

	public Resultado getResultadoJ2() {
		return resultadoJ2;
	}

	public void setResultadoJ2(Resultado resultadoJ2) {
		this.resultadoJ2 = resultadoJ2;
	}

	public String getMensagemJ1() {
		return mensagemJ1;
	}

	public void setMensagemJ1(String mensagemJ1) {
		this.mensagemJ1 = mensagemJ1;
	}

	public String getMensagemJ2() {
		return mensagemJ2;
	}

	public void setMensagemJ2(String mensagemJ2) {
		this.mensagemJ2 = mensagemJ2;
	}

	public String getMensagemGeral() {
		return mensagemGeral;
	}

	public void setMensagemGeral(String mensagemGeral) {
		this.mensagemGeral = mensagemGeral;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}



	public enum Fase{
		AGUARDANDO,
		APOSTAS,
		JOGANDO, 
		DEALER,
		RESULTADO
	}
	
	public enum Resultado{
		EM_JOGO,
		GANHOU,
		PERDEU,
		EMPATE,
		BLACKJACK
	}
}
