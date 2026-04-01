import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CastVote extends Remote {
	void vote(String ticket, int choice) throws RemoteException;

	String requestTicket() throws RemoteException;

	String getVotingResults(String ticket) throws RemoteException;

	String[] getVotingOptions() throws RemoteException;
}
