package in.ac.jyothyit.elevate.corejava.coding;
import java.util.*;

class Ball {
    String color;
    int score;

    Ball(String color, int score) {
        this.color = color;
        this.score = score;
    }

    public String toString() {
        return color;
    }
}

class Player {
    int id;
    List<Ball> ballsTaken;
    int totalScore;

    Player(int id) {
        this.id = id;
        ballsTaken = new ArrayList<>();
        totalScore = 0;
    }

    void takeBall(Ball ball) {
        ballsTaken.add(ball);
        totalScore += ball.score;
    }

    public String toString() {
        return "Player " + id + ": Balls = " + ballsTaken + ", Total Score = " + totalScore;
    }
}

class Game {
    List<Ball> basket;
    List<Player> players;
    Random rand;

    Game() {
        basket = new ArrayList<>();
        players = new ArrayList<>();
        rand = new Random();
        initializeBasket();
    }

    void initializeBasket() {
        addBalls("Red", 4, 4);
        addBalls("Blue", 4, 3);
        addBalls("Green", 4, 2);
        addBalls("Yellow", 4, 1);
    }

    void addBalls(String color, int count, int score) {
        for (int i = 0; i < count; i++) {
            basket.add(new Ball(color, score));
        }
    }

    void playGame(int numberOfPlayers) {
        for (int i = 1; i <= numberOfPlayers; i++) {
            List<Ball> tempBasket = new ArrayList<>(basket); // Refill basket for each player
            Player player = new Player(i);
            for (int j = 0; j < 4; j++) {
                int index = rand.nextInt(tempBasket.size());
                Ball chosenBall = tempBasket.remove(index);
                player.takeBall(chosenBall);
            }
            players.add(player);
        }
    }

    void displayResults() {
        players.sort((p1, p2) -> p2.totalScore - p1.totalScore);
        for (Player p : players) {
            System.out.println(p);
        }
    }
}

