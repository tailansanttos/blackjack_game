package cliente;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.Scanner;

import comum.BlackJackInteface;
import comum.Carta;
import comum.EstadoJogo;
import comum.EstadoJogo.Fase;

public class BlackJackCliente {
	
	private BlackJackInteface servidor;
	private String meuId;
	private final Scanner scanner = new Scanner(System.in);
	private volatile boolean rodando =true;
	private Fase faseAnterior = null;
	private boolean acaoRealizada = false;
	
	public void iniciar(String ip) {
		try {
			Registry registry = LocateRegistry.getRegistry(ip, 1099);
			servidor = (BlackJackInteface) registry.lookup("Blackjack");
			System.out.println("Conectado ao servidor!");
			System.out.println("Digite seu nome: ");
			String nome = scanner.nextLine();
			
			meuId = servidor.entrar(nome);
			if(meuId == null) {
				System.out.println("Sala cheia! Tente novamente mais tarde");
				return;
			}
			} catch (Exception e) {
				System.out.println("Erro ao conectar: " + e.getMessage());
			}
		}
	
	
	private void iniciarPolling() {
		Thread threadPolling = new Thread(() -> {
			while(rodando) {
				try {
					EstadoJogo estado = servidor.getEStado(meuId);
					processarEstado(estado);
					Thread.sleep(1000);
				}catch (Exception e) {
					System.err.println("Erro no polling: " + e.getMessage());
				}
			}
		});
		threadPolling.setDaemon(true);
		threadPolling.start();
		
		while(rodando) {
			try {
				Thread.sleep(500);
				} catch(InterruptedException e) {
					break;
				}
			
		}
	}
	
	private void processarEstado(EstadoJogo estado) {
		Fase fase = estado.getFase();
		
		if(fase != faseAnterior) {
			acaoRealizada = false;
			faseAnterior = fase;
			exibirEstado(estado);
		}
		
		if(!acaoRealizada) {
			switch (fase) {
			case APOSTAS -> processarApostas(estado);
			case JOGANDO -> processarJogando(estado);
			case RESULTADO -> processarResultado(estado);
			default -> {}
			
		}
	}
	}
	
	private void exibirEstado(EstadoJogo estado) {
		System.out.println("\n=================================================");
		System.out.println("      BLACKJACK - " + estado.getFase());
		System.out.println("\n=================================================");
		
		if(estado.getNomeJ1() != null) {
			System.out.println(" " + estado.getNomeJ1() + " (J1) - Saldo: R$" + estado.getSaldoJ1() + " | Aposta: R$" + estado.getApostaJ1());
		}
		if(estado.getNomeJ2() != null) {
			System.out.println(" " + estado.getNomeJ1() + " (J2) - Saldo: R$" + estado.getSaldoJ2() + " | Aposta: R$" + estado.getApostaJ2());
		}
		System.out.println("\n=================================================");

		System.out.println(" Dealer: ");
		if(estado.getMaoDealer() != null & !estado.getMaoDealer().isEmpty()) {
			System.out.println(estado.getMaoDealer().get(0));
			if(estado.isDealerEscondido()) {
				System.out.println(" ??");
			}else {
				for (int i =1; i<estado.getMaoDealer().size(); i++) {
					System.out.println(" " + estado.getMaoDealer().get(i));
				}
				System.out.println(" (" + estado.getPontosDealer() + " pts");
			}
		}
		System.out.println();
		
		// jogador 1
		exibirMao(" " + (estado.getNomeJ1() != null ? estado.getNomeJ1() : "J1"), estado.getMaoJogador1(), estado.getPontosJ1());
		
		//jogador 2
		exibirMao(" " + (estado.getNomeJ2() != null ? estado.getNomeJ2() : "J2"), estado.getMaoJogador2(), estado.getPontosJ2());
		
		System.out.println("--------------------------------------------");
		if(estado.getMensagemGeral() != null && !estado.getMensagemGeral().isEmpty()) {
			System.out.println(" " + estado.getMensagemGeral());
		}
		
		String minhaMsg = meuId.equals("J1") ? estado.getMensagemJ1() : estado.getMensagemJ2();
		if(minhaMsg != null && !minhaMsg.isEmpty()) {
			System.out.println(" >>" + minhaMsg);
		}
		
		System.out.println("==================================================");
		
	}
	
	private void exibirMao(String label, List<Carta> mao, int pontos) {
		System.out.println(label + ": ");
		if(mao == null || mao.isEmpty()) {
			System.out.println(" (sem cartas)");
			return;
		}
		
		for (Carta c: mao) System.out.println(c + " ");
		System.out.println(" (" + pontos + " pts");
	}
	
	private void processarApostas(EstadoJogo estado) {
		boolean jaApostou = meuId.equals("J1") ? estado.isJogador1Pronto() : estado.isJogador2Pronto();
		
		if(jaApostou) {
			System.out.println(" Aguardando outro jogador apostar...");
			acaoRealizada = true;
			return;
		}
		
		
		int saldo = meuId.equals("J1") ? estado.getSaldoJ1() : estado.getSaldoJ2();
		System.out.println(" Seu saldo: R$" + saldo);
		System.out.println(" Digite o valor da aposta: R$");
		
		try {
			int valor = Integer.parseInt(scanner.nextLine().trim());
			if(valor <= 0 || valor > saldo) {
				System.out.println(" Valor inválido! Tente novamente");
				return;
			}
			
			servidor.apostar(meuId, valor);
			acaoRealizada = true;
			System.out.println(" Aguardando outro jogador.");
			
		}catch (Exception e) {
			 System.out.println(" Entrada inválida");
		}
	}
	
	private void processarJogando(EstadoJogo estado) {
		boolean jaTerminou = meuId.equals("J1") ? estado.isJogador1Pronto() : estado.isJogador2Pronto();
		
		if(jaTerminou) {
			System.out.println(" Aguardando outro jogador apostar...");
			acaoRealizada = true;
			return;
		}
		
		int minhasMaos = meuId.equals("J1") ? estado.getMaoJogador1().size() : estado.getMaoJogador2().size();
		
		System.out.println(" Sua vex. O que deseja fazer?");
		System.err.println("[1] Pedir carta");
		System.out.println("[2] Parar");
		
		if(minhasMaos ==2) {
			System.out.println("[3] Dobrar aposta");
		}
		System.err.println(" Opção: ");
		
		try {
			String opcao = scanner.nextLine().trim();
			switch (opcao) {
			case "1" -> { servidor.pedirCarta(meuId); acaoRealizada = true;}
			case "2" -> { servidor.parar(meuId); acaoRealizada = true;} 
			case "3" -> { 
				if (minhasMaos ==2) {
					servidor.dobrar(meuId); acaoRealizada = true;}
				else System.out.println(" Double não disponivel agora.");
				}
			default -> System.out.println(" Opção inválida;");
			}
 			}catch (Exception e) {
 				System.out.println(" Erro ao enviar ação: " + e.getMessage());
 			}
		
	}
	
	private void processarResultado(EstadoJogo estado) {
		acaoRealizada = true;
		System.out.println(" Nova rodada em 5 segundos...");
	}
	
}

