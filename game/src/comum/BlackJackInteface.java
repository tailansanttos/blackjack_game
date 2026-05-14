package comum;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface BlackJackInteface extends Remote{
	String entrar(String nome) throws RemoteException;
	void apostar(String id, int valor) throws RemoteException;
	void pedirCarta(String id) throws RemoteException;
	
	void parar(String id) throws RemoteException;
	void dobrar(String id)throws RemoteException;
	
	EstadoJogo getEStado(String id)throws RemoteException;

}
