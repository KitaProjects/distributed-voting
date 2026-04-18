import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class BadVotingClient {
	public static void main(String[] args) {
		try {
			Registry registry = LocateRegistry.getRegistry("localhost", 1099);
			CastVote serv = (CastVote) registry.lookup("VotingServ");

			// test 1: invalid ticket
			System.out.println("[TEST 1] Invalid Ticket");
			try {
				serv.vote("FAKE123", 0);
				System.out.println("[FAIL] Should have rejected fake ticket");
			} catch (Exception e) {
				System.out.println("[PASS] Server rejected fake ticket: " + e.getMessage());
			}

			// test 2: results before voting
			System.out.println("\n[TEST 2] Results Before Voting");
			try {
				String ticket = serv.requestTicket();
				System.out.println("[INFO] Got ticket: " + ticket);
				serv.getVotingResults(ticket);
				System.out.println("[FAIL] Should have rejected results request");
			} catch (Exception e) {
				System.out.println("[PASS] Server rejected early results: " + e.getMessage());
			}

			// test 3: double voting
			System.out.println("\n[TEST 3] Double Voting");
			try {
				String ticket = serv.requestTicket();
				System.out.println("[INFO] Got ticket: " + ticket);
				serv.vote(ticket, 0);
				System.out.println("[INFO] First vote accepted");
				serv.vote(ticket, 1);
				System.out.println("[FAIL] Should have rejected second vote");
			} catch (Exception e) {
				System.out.println("[PASS] Server rejected double vote: " + e.getMessage());
			}

		} catch (Exception e) {
			System.err.println("[ERROR] " + e.getMessage());
		}
	}
}
