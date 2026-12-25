package assig3_3;

public class TomatoesThread extends Thread {
    private final SlicerMachine machine;

    public TomatoesThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted() && machine.addOneTomato()) {
                // A method call blocks until the chamber allows this action.
            }
        } catch (InterruptedException e) {
            interrupt();
        } finally {
            machine.stopMachine();
        }
    }
}
