package servidor;

import java.util.Scanner;

import cliente.BlackJackCliente;

public class ClienteMain {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println(" Digite o IP do servidor (Enter pra localhost): ");
		String ip = scanner.nextLine().trim();
		
		if(ip.isEmpty()) {
			ip = "localhost";
		}
		BlackJackCliente cliente = new BlackJackCliente();
		cliente.iniciar(ip);
	}
	
	
}
