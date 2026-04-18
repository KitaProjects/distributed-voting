# Distributed voting assignment

In the terminal on seperate instances (assuming Java SDK is installed):
```
> javac *.java
> java VotingServer
> java VotingClient
> java BadVotingClient
```

The server will run on port 1099.

## Testing

- The `VotingServer` must be run first to accept client
- Each individual `VotingClient` will run as a user would expect to use. You may try submitting a bad option including
but not limited to: -1, 1.5, 7 etc.
- The `BadVotingClient` will simulate spoofing an ID, trying to get results before voting and trying to vote twice

---

Thank you for looking through my work, if there are any issues I will try to keep
an eye on my email at <sgkcarol@liverpool.ac.uk> 😊
