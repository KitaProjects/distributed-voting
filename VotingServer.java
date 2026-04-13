import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class VotingServer {
	public static void main(String[] args) {
		try {
			CastVoteImp voteServer = new CastVoteImp();

			Registry registry = LocateRegistry.createRegistry(1099);

			registry.rebind("VotingServ", voteServer);

			System.out.println("[INFO] voting server running...");
			System.out.println("[DONE] waiting for clients to connect...");

		} catch (Exception e) {
			System.err.println("[SERVER ERROR] " + e.getMessage());
			e.printStackTrace();
		}
	}
}
