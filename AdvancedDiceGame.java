import java.util.*;

class Player {
    String name;
    int totalScore;

    public Player(String name) {
        this.name = name;
        this.totalScore = 0;
    }
}

class DiceGame {

    private ArrayList<Player> players;
    private ArrayList<Integer> rollHistory;
    private HashMap<Integer, Integer> frequency;
    private Stack<Integer> undoStack;

    private int highestRoll;
    private Random random;

    public DiceGame() {
        players = new ArrayList<>();
        rollHistory = new ArrayList<>();
        frequency = new HashMap<>();
        undoStack = new Stack<>();
        random = new Random();
        highestRoll = 0;
    }

    public void addPlayer(String name) {
        players.add(new Player(name));
    }

    private int rollDice() {
        return random.nextInt(6) + 1;
    }

    public void playRound() {
        if (players.isEmpty()) {
            System.out.println("No players added!");
            return;
        }

        for (Player p : players) {
            int value = rollDice();
            p.totalScore += value;
            rollHistory.add(value);
            undoStack.push(value);

            if (value > highestRoll) {
                highestRoll = value;
            }

            if (frequency.containsKey(value)) {
                frequency.put(value, frequency.get(value) + 1);
            } else {
                frequency.put(value, 1);
            }

            System.out.println(p.name + " rolled: " + value);
        }
    }

    public void undoLastRoll() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo!");
            return;
        }

        int last = undoStack.pop();
        rollHistory.remove(rollHistory.size() - 1);

        // reduce frequency
        int count = frequency.get(last);
        if (count == 1) {
            frequency.remove(last);
        } else {
            frequency.put(last, count - 1);
        }

        System.out.println("Last roll " + last + " removed from history.");
    }

    public void showLeaderboard() {
        System.out.println("\n--- Leaderboard ---");

        // Sort players by score (Descending)
        players.sort((a, b) -> b.totalScore - a.totalScore);

        for (Player p : players) {
            System.out.println(p.name + " : " + p.totalScore);
        }

        System.out.println("-------------------");
    }

    public void showStatistics() {
        if (rollHistory.isEmpty()) {
            System.out.println("No rolls yet!");
            return;
        }

        int total = 0;
        for (int val : rollHistory) {
            total += val;
        }

        double average = (double) total / rollHistory.size();

        System.out.println("\n--- Game Statistics ---");
        System.out.println("Total Rolls: " + rollHistory.size());
        System.out.println("Average Roll: " + average);
        System.out.println("Highest Roll: " + highestRoll);

        System.out.println("Frequency:");
        for (int key : frequency.keySet()) {
            System.out.println(key + " occurred " + frequency.get(key) + " times");
        }
        System.out.println("-----------------------");
    }

    public void resetGame() {
        rollHistory.clear();
        frequency.clear();
        undoStack.clear();
        highestRoll = 0;

        for (Player p : players) {
            p.totalScore = 0;
        }

        System.out.println("Game has been reset!");
    }
}

public class AdvancedDiceGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DiceGame game = new DiceGame();

        System.out.print("Enter number of players: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter name of Player " + i + ": ");
            String name = sc.nextLine();
            game.addPlayer(name);
        }

        int choice;

        do {
            System.out.println("\n=== Dice Game Menu ===");
            System.out.println("1. Play Round");
            System.out.println("2. Undo Last Roll");
            System.out.println("3. Show Leaderboard");
            System.out.println("4. Show Statistics");
            System.out.println("5. Reset Game");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    game.playRound();
                    break;
                case 2:
                    game.undoLastRoll();
                    break;
                case 3:
                    game.showLeaderboard();
                    break;
                case 4:
                    game.showStatistics();
                    break;
                case 5:
                    game.resetGame();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}