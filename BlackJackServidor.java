package servidor;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;

import comum.Baralho;
import comum.BlackJackInteface;
import comum.EstadoJogo;
import comum.EstadoJogo.Fase;
import comum.Mao;

public class BlackJackServidor extends UnicastRemoteObject implements BlackJackInteface{
	private static final long serialVersionUID = 1L;
	private final Baralho baralho;
	private final Mao maoJ1, maoJ2, maoDealer;
	
	private String nomeJ1, nomeJ2;
	private int saldoJ1 = 1000, saldoJ2 =1000;
	private int apostaJ1 = 0, apostaJ2 = 0;
	private Fase fase = Fase.AGUARDANDO;
	private boolean j1Pronto = false, j2Pronto = false;
	private int totalJogadores = 0;
	private String mensagemJ1 = "", mensagemJ2 = "", mensagemGeral = "";
	
	public BlackJackServidor() throws RemoteException{
		super();
		this.baralho = new Baralho();
		this.maoJ1 = new Mao();
		this.maoJ2 = new Mao();
		this.maoDealer = new Mao();
	}

	@Override
	public String entrar(String nome) throws RemoteException {
		if (totalJogadores >=2) return null;
		totalJogadores++;
		if(totalJogadores == 1) {
			nomeJ1 = nome;
			System.out.println(("[Servidor] " + nome + " entrou como J1."));
			return "J1";
		}else {
			nomeJ2 = nome;
			System.out.println(("[Servidor] " + nome + " entrou como J2."));
			iniciarFAseApostas();
			return "J2";

		}
	}

	@Override
	public synchronized void apostar(String id, int valor) throws RemoteException {
		if(fase != Fase.APOSTAS) return;
		if (id.equals("J1") && j1Pronto) {
			apostaJ1 = valor;
			saldoJ1 -=valor;
			j1Pronto = true;
			mensagemJ1 = "Aposta de R$ " + valor + " registrada.";
			System.out.println("[Servidor] J1 apostou " + valor);
			
			}else if(id.equals("J2") && j2Pronto) {
				apostaJ2 = valor;
				saldoJ2 -=valor;
				j2Pronto = true;
				mensagemJ2 = "Aposta de R$ " + valor + " registrada.";
				System.out.println("[Servidor] J2 apostou " + valor);
			}
		
		if(j1Pronto && j2Pronto) distribuirCartas();
		
		
	}

	@Override
	public synchronized void pedirCarta(String id) throws RemoteException {
		if(fase != Fase.JOGANDO) return;
		
		if (id.equals("J1") && !j1Pronto) {
			maoJ1.adicionarCartas(baralho.comprarCarta());
			if (maoJ1.estourou()) {
				mensagemJ1 = "Você estourou com " + maoJ1.calcularPontos() + " pontos.";
				j1Pronto =true;
			}
				else if (id.equals("J2") && !j2Pronto) {
					maoJ2.adicionarCartas(baralho.comprarCarta());
					if(maoJ2.estourou()) {
						mensagemJ2 = "Você estourou com " + maoJ2.calcularPontos() + " pontos.";
						j2Pronto = true;

					}
					
				}
				verificarFimJogando();
			}
			
		}
	private void verificarFimJogando() {
		if(j1Pronto && j2Pronto) {
			faseDealer();
		}
		
	}
	

	@Override
	public synchronized void parar(String id) throws RemoteException {
		if(fase != Fase.JOGANDO) return;
		if(id.equals("J1") && !j1Pronto) {
			j1Pronto = true;
			mensagemJ1 = "Você parou com " + maoJ1.calcularPontos() + " pontos!";
			}else if(id.equals("J2") && !j2Pronto) {
				j2Pronto = true;
				mensagemJ2 = "Você parou com " + maoJ2.calcularPontos() + " pontos!";
			}
			verificarFimJogando();
		
		
	}

	@Override
	public synchronized void dobrar(String id) throws RemoteException {
		if(fase != Fase.JOGANDO) return;
		if(id.equals("J1") && !j1Pronto && maoJ1.getCartas().size() == 2) {
			saldoJ1 -= apostaJ1;
			apostaJ1 *= 2;
			maoJ1.adicionarCartas(baralho.comprarCarta());
			j1Pronto = true;
			mensagemJ1 = "Double! Aposta dobrada para R$" + apostaJ1 + ".";
		}else if(id.equals("J2") && !j2Pronto && maoJ2.getCartas().size() == 2) {
			saldoJ2 -= apostaJ2;
			apostaJ2 *= 2;
			maoJ2.adicionarCartas(baralho.comprarCarta());
			j2Pronto = true;
			mensagemJ2 = "Double! Aposta dobrada para R$" + apostaJ2 + ".";
		}
		verificarFimJogando();

		
	}

	@Override
	public synchronized EstadoJogo getEStado(String id) throws RemoteException {
		return montarEstado();
	}
	
	private void iniciarFAseApostas() {
		fase = fase.APOSTAS;
		j1Pronto = false;
		j2Pronto = false;
		mensagemGeral = "Faça sua  aposta!";
		System.out.println("[Servidor] Fase de apostas iniciada.");
	}
	
	private void distribuirCartas() {
		maoJ1.limpar();
		maoJ2.limpar();
		maoDealer.limpar();
		
		maoJ1.adicionarCartas(baralho.comprarCarta());
		maoJ1.adicionarCartas(baralho.comprarCarta());
		maoJ2.adicionarCartas(baralho.comprarCarta());
		maoJ2.adicionarCartas(baralho.comprarCarta());
		maoDealer.adicionarCartas(baralho.comprarCarta());
		maoDealer.adicionarCartas(baralho.comprarCarta());
		
		fase = fase.JOGANDO;
		j1Pronto = false;
		j2Pronto = false;
		mensagemGeral = "Cartas distribuidas! Faça sua jogada!";
		
		if(maoJ1.temBlackJack()) {
			j1Pronto = true;
			mensagemJ1 = "Blackjack natural";
		}
		if(maoJ2.temBlackJack()) {
			j2Pronto = true;
			mensagemJ2 = "Black natural";
		}
		verificarFimJogando();
		System.out.println("[Servidor] Cartas distribuidas");
	}
	
	
	private void faseDealer() {
		fase = Fase.DEALER;
		mensagemGeral = "[Servidor] fase do Dealer";
		while (maoDealer.calcularPontos() <= 16) {
			maoDealer.adicionarCartas(baralho.comprarCarta());
		}
		calcularResultados();
	}
	
	private void calcularResultados() {
		// TODO Auto-generated method stub
		
	}

	private void calcularResultado() {
		fase = Fase.RESULTADO;
		int pontosDealer = maoDealer.calcularPontos();
		boolean dealerBj = maoDealer.temBlackJack();
		
		int pJ1 = maoJ1.calcularPontos();
		if(maoJ1.estourou()) {
			mensagemJ1 = "Você estourou! Perdeu otário";
			
		}else if(maoJ1.temBlackJack() && !dealerBj) {
			int ganho = (int)(apostaJ1 * 1.5);
			saldoJ1 += ganho + apostaJ1;
			mensagemJ1 = "Blackjack! Ganhou R$" + ganho;
			
		}else if(maoJ1.temBlackJack() & dealerBj) {
			saldoJ1 += apostaJ1;
			mensagemJ1 = "Empate, ambos com blackjack. Apostas devolvidas.";
			
		}else mensagemJ1 = "Você perdeu, otário.";
		
		
		
		int pJ2 = maoJ2.calcularPontos();
		if(maoJ2.estourou()) {
			mensagemJ2 = "Você estourou! Perdeu otário";
		} else if(maoJ2.temBlackJack() && !dealerBj) {
			int ganho = (int)(apostaJ2 * 1.5);
			saldoJ2 += ganho + apostaJ2;
			mensagemJ2 = mensagemJ1 = "Blackjack! Ganhou R$" + ganho;
			
		}else if(maoJ2.temBlackJack() && dealerBj) {
			saldoJ2 += apostaJ2;
			mensagemJ2 = "Empate, ambos com blackjack. Apostas devolvidas.";
			
		}else if(maoDealer.estourou() || pJ2 > pontosDealer) {
			saldoJ2 += apostaJ2 * 2;
			mensagemJ2 = "Você ganhou! + " + apostaJ2;
			
		}else if(pJ2 == pontosDealer) {
			saldoJ2 += apostaJ2;
			mensagemJ2 = "Empate! Aposta devolvida";
		}else mensagemJ2 = "Você perdeu! -" + apostaJ2;
		
		mensagemGeral = "Dealer: " + pontosDealer;
		System.out.println("[Servidor] Resultado calculando.");
		
		
		new Thread(() -> {
			try {
				Thread.sleep(5000);
				resetarRodada();
			} catch (InterruptedException ep) {
				Thread.currentThread().interrupt();
				
			}
			
		}).start();
	}
	
	private synchronized void resetarRodada() {
		maoJ1.limpar();
		maoJ2.limpar();
		maoDealer.limpar();
		apostaJ1 = 0;
		apostaJ2 = 0;
		j1Pronto = false;
		j2Pronto = false;
		mensagemJ1 = "";
		mensagemJ2 = "";
		mensagemGeral = "Nova rodada iniciando! Faça sua aposta";
		fase = Fase.APOSTAS;
		System.out.println("[Servidor] Nova rodada iniciada.");
	}
	
	
	private EstadoJogo montarEstado() {
		EstadoJogo estado = new EstadoJogo();
		estado.setFase(fase);
		estado.setNomeJ1(nomeJ1);
		estado.setNomeJ2(nomeJ2);
		estado.setSaldoJ1(saldoJ1);
		estado.setSaldoJ2(saldoJ2);
		estado.setApostaJ1(apostaJ1);
		estado.setApostaJ2(apostaJ2);
		estado.setJogador1Pronto(j1Pronto);
		estado.setJogador2Pronto(j2Pronto);
		estado.setMaoJogador1(new ArrayList<>(maoJ1.getCartas()));
		estado.setMaoJogador2(new ArrayList<>(maoJ2.getCartas()));
		estado.setPontosJ1(maoJ1.calcularPontos());
		estado.setPontosJ2(maoJ2.calcularPontos());
		estado.setMensagemJ1(mensagemJ1);
		estado.setMensagemJ2(mensagemJ2);
		estado.setMensagemGeral(mensagemGeral);
		
		
		boolean esconder = (fase == Fase.JOGANDO || fase == Fase.APOSTAS);
		estado.setDealerEscondido(esconder);
		estado.setMaoDealer(new ArrayList<>(maoDealer.getCartas()));
		estado.setPontosDealer(esconder ? maoDealer.calcularPontos() : maoDealer.calcularPontos());
		return estado;
	}

}
