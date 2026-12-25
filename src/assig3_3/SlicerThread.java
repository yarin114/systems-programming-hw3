package assig3_3;

public class SlicerThread extends Thread {
    private final SlicerMachine machine;

    public SlicerThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted() && machine.sliceVegetables()) {
                // A method call blocks until the chamber allows this action.
            }
        } catch (InterruptedException e) {
            interrupt();
        } finally {
            machine.stopMachine();
        }
    }
}
