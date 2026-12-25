package assig3_3;

public class CucumberThread extends Thread {
    private final SlicerMachine machine;

    public CucumberThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted() && machine.addOneCucumber()) {
                // A method call blocks until the chamber allows this action.
            }
        } catch (InterruptedException e) {
            interrupt();
        } finally {
            machine.stopMachine();
        }
    }
}
