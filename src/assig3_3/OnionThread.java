package assig3_3;

public class OnionThread extends Thread {
    private final SlicerMachine machine;

    public OnionThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted() && machine.addOneOnion()) {
                // A method call blocks until the chamber allows this action.
            }
        } catch (InterruptedException e) {
            interrupt();
        } finally {
            machine.stopMachine();
        }
    }
}
