package assig3_2;

import java.util.concurrent.ThreadLocalRandom;

public class GamePlay {
    static final int MAX_ROUNDS = 10;
    private boolean coin_available;
    private int rounds_counter;
    private boolean judgeAllows;
    private boolean coinInUse;

    public synchronized void makeCoinAvail(boolean val) {
        judgeAllows = val;
        updateAvailability();
    }

    private void updateAvailability() {
        coin_available = judgeAllows && !coinInUse;
        if (coin_available || rounds_counter == MAX_ROUNDS) {
            notifyAll();
        }
    }

    public boolean flipCoin() throws InterruptedException {
        synchronized (this) {
            if (!coin_available && rounds_counter < MAX_ROUNDS) {
                System.out.println(Thread.currentThread().getName() + " is waiting for coin");
            }
            while (!coin_available && rounds_counter < MAX_ROUNDS) {
                wait();
            }
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedException();
            }
            if (rounds_counter >= MAX_ROUNDS) {
                return false;
            }
            System.out.println(Thread.currentThread().getName() + " is flipping coin");
            coinInUse = true;
            rounds_counter++;
            updateAvailability();
        }
        try {
            return ThreadLocalRandom.current().nextInt(2) == 1;
        } finally {
            synchronized (this) {
                coinInUse = false;
                updateAvailability();
            }
        }
    }

    public synchronized int getNumOfRounds() {
        return rounds_counter;
    }
}
