import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class VotingClient {
	public static void main(String[] args) {
		try {
			Registry registry = LocateRegistry.getRegistry("localhost", 1099);

			CastVote serv = (CastVote) registry.lookup("VotingServ");

			System.out.println("[INFO] connected to voting server");

			// 1: Request ticket
			String ticket = serv.requestTicket();
			System.out.println("[INFO] ticket number " + ticket);

			// 2: get and display available voting options
			String[] options = serv.getVotingOptions();
			System.out.println("\n[INFO] Available voting options:");
			for (int i = 0; i < options.length; i++) {
				System.out.println(i + " " + options[i]);
			}

			// 3: ask user to pick an option
			Scanner scanner = new Scanner(System.in);
			int choice = -1;

			while (choice < 0 || choice >= options.length) {
				System.out.print("\n[INPUT] Enter number for your choice: ");
				try {
					choice = Integer.parseInt(scanner.nextLine().trim());
					if (choice < 0 || choice >= options.length) {
						System.out.println("[ERROR] Only numbers 0 -> " + (options.length - 1)
								+ " allowed");
					}
				} catch (NumberFormatException e) {
					System.out.println("[ERROR] invalid number");
				}
			}

			// 4: cast vote
			serv.vote(ticket, choice);
			System.out.println("[DONE] vote cast: " + options[choice]);

			// 5: request and display results
			String results = serv.getVotingResults(ticket);
			System.out.println(results);

			scanner.close();

		} catch (Exception e) {
			System.err.println("[CLIENT ERROR] " + e.getMessage());
		}
	}
}
