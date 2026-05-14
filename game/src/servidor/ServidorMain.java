package servidor;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServidorMain {
	public static void main(String[] args) {
		try {
			BlackJackServidor servidor = new BlackJackServidor();
			Registry registry = LocateRegistry.createRegistry(1099);
			
			System.out.println("Servidor rodando na porta 1099");
			System.out.println("Aguardando jogadores...");
		}catch (Exception e) {
			System.err.print("Erro ao iniciar servidor: " + e.getMessage());
			e.printStackTrace();
		}
	}

}
