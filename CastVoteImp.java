import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public class CastVoteImp extends UnicastRemoteObject implements CastVote {
	// book genres voting, given in order of my personal preference!
	// (best to worst, top to bottom)
	private final String[] votingOptions = {
			"Romance",
			"Fantasy",
			"Sci-fi",
			"Thriller",
			"Historical",
			"Horror"
	};

	private final AtomicInteger[] voteCounts;

	private final Set<String> validTickets = ConcurrentHashMap.newKeySet();
	private final Set<String> votedTickets = ConcurrentHashMap.newKeySet();

	public CastVoteImp() throws RemoteException {
		super();

		voteCounts = new AtomicInteger[votingOptions.length];
		for (int i = 0; i < voteCounts.length; i++) {
			voteCounts[i] = new AtomicInteger(0);
		}
	}

	@Override
	public String requestTicket() {
		String ticket = String
				.valueOf(100000 + ThreadLocalRandom.current().nextInt(900000));
		validTickets.add(ticket);
		System.out.println("Ticket issued: " + ticket);
		return ticket;
	}

	@Override
	public void vote(String ticket, int choice) throws RemoteException {
		if (!validTickets.contains(ticket)) {
			throw new RemoteException("[ERROR] Invalid ticket => request a ticket first");
		}
		if (votedTickets.contains(ticket)) {
			throw new RemoteException("[ERROR] Invalid vote => ticket has already voted");
		}
		if (choice < 0 || choice >= votingOptions.length) {
			throw new RemoteException("[ERROR] Invalid choice => select a valid option");
		}

		voteCounts[choice].incrementAndGet();
		votedTickets.add(ticket);

		System.out.println("[INFO] Vote recorded: ticket=" + ticket + ", choice=" + votingOptions[choice]);
	}

	@Override
	public String getVotingResults(String ticket) throws RemoteException {
		if (!validTickets.contains(ticket)) {
			throw new RemoteException("[ERROR] Invalid ticket => Request a ticket first");
		}

		if (!votedTickets.contains(ticket)) {
			throw new RemoteException("[ERROR] Unable to view results before voting");
		}

		int total = 0;
		for (AtomicInteger count : voteCounts) {
			total += count.get();
		}

		StringBuilder sb = new StringBuilder();

		sb.append("\nVOTING RESUTLS\n");

		for (int i = 0; i < votingOptions.length; i++) {
			int count = voteCounts[i].get();
			double percent = (count * 100.0) / total;
			sb.append(String.format("%s : %d votes (%.1f%%)\n", votingOptions[i], count, percent));
		}

		sb.append("Total votes cast: " + total + "\n");
		sb.append("---\n");

		return sb.toString();
	}

	@Override
	public String[] getVotingOptions() {
		return votingOptions;
	}
}
