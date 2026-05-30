import java.util.ArrayDeque;
import java.util.Queue;

public class VolleyballWaitlist {
    private Queue<Player> currentGame;
    private Queue<Player> waitlist;
    private int maxPlayers;

    public VolleyballWaitlist(int maxPlayers) {
        this.maxPlayers = maxPlayers;
        this.currentGame = new ArrayDeque<>();
        this.waitlist = new ArrayDeque<>();
    }

    public void join(String firstName) {
        if (hasFirstName(firstName)) {
            System.out.println("There is already someone named " + firstName + ".");
            System.out.println("Please enter a last name too.");
            return;
        }

        Player newPlayer = new Player(firstName, "");

        if (currentGame.size() < maxPlayers) {
            currentGame.offer(newPlayer);
            System.out.println(firstName + " added to the current game.");
        } else {
            waitlist.offer(newPlayer);
            System.out.println(firstName + " added to the waitlist.");
        }
    }

    public void join(String firstName, String lastName) {
        Player newPlayer = new Player(firstName, lastName);

        if (hasExactPlayer(newPlayer)) {
            System.out.println(firstName + " " + lastName + " is already in the system.");
            return;
        }

        if (currentGame.size() < maxPlayers) {
            currentGame.offer(newPlayer);
            System.out.println(newPlayer + " added to the current game.");
        } else {
            waitlist.offer(newPlayer);
            System.out.println(newPlayer + " added to the waitlist.");
        }
    }

    public void endGame() {
        System.out.println("Game ended.");

        while (!currentGame.isEmpty()) {
            Player player = currentGame.poll();
            waitlist.offer(player);
        }

        fillCurrentGame();
    }

    private void fillCurrentGame() {
        while (currentGame.size() < maxPlayers && !waitlist.isEmpty()) {
            Player nextPlayer = waitlist.poll();
            currentGame.offer(nextPlayer);
            System.out.println(nextPlayer + " moved into the current game.");
        }
    }

    public void leave(String firstName, String lastName) {
        Player player = new Player(firstName, lastName);

        if (currentGame.remove(player)) {
            System.out.println(player + " left the current game.");
            fillCurrentGame();
        } else if (waitlist.remove(player)) {
            System.out.println(player + " left the waitlist.");
        } else {
            System.out.println(player + " was not found.");
        }
    }

    private boolean hasFirstName(String firstName) {
        for (Player player : currentGame) {
            if (player.getFirstName().equalsIgnoreCase(firstName)) {
                return true;
            }
        }

        for (Player player : waitlist) {
            if (player.getFirstName().equalsIgnoreCase(firstName)) {
                return true;
            }
        }

        return false;
    }

    private boolean hasExactPlayer(Player target) {
        for (Player player : currentGame) {
            if (player.equals(target)) {
                return true;
            }
        }

        for (Player player : waitlist) {
            if (player.equals(target)) {
                return true;
            }
        }

        return false;
    }

    public void printStatus() {
        System.out.println("Current game: " + currentGame);
        System.out.println("Waitlist: " + waitlist);
    }

    public static void main(String[] args) {
        VolleyballWaitlist app = new VolleyballWaitlist(4);

        app.join("Tim");
        app.join("Alex");
        app.join("Sarah");
        app.join("Kevin");

        app.join("Jenny");
        app.join("Mike");

        app.printStatus();

        app.endGame();

        app.printStatus();

        app.join("Tim"); // rejected because Tim already exists
        app.join("Tim", "Tran"); // accepted if Tim Tran is not already there

        app.printStatus();
    }
}

class Player {
    private String firstName;
    private String lastName;

    public Player(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public boolean equals(Object other) {
        if (!(other instanceof Player)) {
            return false;
        }

        Player otherPlayer = (Player) other;

        return firstName.equalsIgnoreCase(otherPlayer.firstName)
            && lastName.equalsIgnoreCase(otherPlayer.lastName);
    }

    public String toString() {
        if (lastName.equals("")) {
            return firstName;
        }

        return firstName + " " + lastName;
    }
}