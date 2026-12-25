package assig3_2;

public class Gamer extends Thread {
    private int goodFlipsCounter;
    private final GamePlay game;

    public Gamer(GamePlay game) {
        this.game = game;
    }

    public void play() {
        try {
            while (!isInterrupted() && game.getNumOfRounds() < GamePlay.MAX_ROUNDS) {
                if (game.flipCoin()) {
                    goodFlipsCounter++;
                }
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void run() {
        play();
    }

    public int getScore() {
        return goodFlipsCounter;
    }
}
