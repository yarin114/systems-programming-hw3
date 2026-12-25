package assig3_2;

public class Judge extends Thread {
    private final GamePlay game;

    public Judge(GamePlay game) {
        this.game = game;
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                game.makeCoinAvail(false);
                Thread.sleep(1000);
                game.makeCoinAvail(true);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            interrupt();
        } finally {
            game.makeCoinAvail(false);
        }
    }
}
