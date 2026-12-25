package assig3_3;

public class SlicerMachine {
    private int numOfCucumbers;
    private int numOfTomatoes;
    private int numOfOnions;
    private int numOfPreparedSalads;
    private final int cucumbersNeededForOneSalad = 5;
    private final int tomatoesNeededForOneSalad = 3;
    private final int onionsNeededForOneSalad = 1;
    private final int target;
    private boolean stopped;

    public SlicerMachine(int target) {
        if (target < 0) {
            throw new IllegalArgumentException("Number of salads must be non-negative");
        }
        this.target = target;
    }

    private boolean isDone() {
        return stopped || numOfPreparedSalads >= target;
    }

    public synchronized void stopMachine() {
        stopped = true;
        notifyAll();
    }

    public synchronized boolean addOneCucumber() throws InterruptedException {
        while (!isDone() && numOfCucumbers >= cucumbersNeededForOneSalad) {
            wait();
        }
        if (isDone()) return false;
        numOfCucumbers++;
        System.out.println("adding one cucumber to the machine");
        notifyAll();
        return true;
    }

    public synchronized boolean addOneTomato() throws InterruptedException {
        while (!isDone() && numOfTomatoes >= tomatoesNeededForOneSalad) {
            wait();
        }
        if (isDone()) return false;
        numOfTomatoes++;
        System.out.println("adding one tomato to the machine");
        notifyAll();
        return true;
    }

    public synchronized boolean addOneOnion() throws InterruptedException {
        while (!isDone() && numOfOnions >= onionsNeededForOneSalad) {
            wait();
        }
        if (isDone()) return false;
        numOfOnions++;
        System.out.println("adding one onion to the machine");
        notifyAll();
        return true;
    }

    public synchronized boolean sliceVegetables() throws InterruptedException {
        while (!isDone() && !hasEnoughVegetables()) {
            wait();
        }
        if (isDone()) return false;
        makeNewSalad();
        notifyAll();
        return true;
    }

    private boolean hasEnoughVegetables() {
        return numOfCucumbers == cucumbersNeededForOneSalad
            && numOfTomatoes == tomatoesNeededForOneSalad
            && numOfOnions == onionsNeededForOneSalad;
    }

    private void makeNewSalad() {
        System.out.println("== preparing one more salad ==");
        numOfPreparedSalads++;
        numOfCucumbers -= cucumbersNeededForOneSalad;
        numOfTomatoes -= tomatoesNeededForOneSalad;
        numOfOnions -= onionsNeededForOneSalad;
    }

    public synchronized int getNumOfPreparedSalads() {
        return numOfPreparedSalads;
    }
}
