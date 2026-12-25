package assig3_3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Please Type How Many Salads To Prepare:");
        try (Scanner scan = new Scanner(System.in)) {
            final int numOfSaladsToPrepare = scan.nextInt();
            if (numOfSaladsToPrepare < 0) {
                throw new IllegalArgumentException("Number of salads must be non-negative");
            }
            System.out.println("Preparing " + numOfSaladsToPrepare + " Salads...");
            SlicerMachine machine = new SlicerMachine(numOfSaladsToPrepare);
            Thread[] workers = {new CucumbersThread(machine), new OnionThread(machine),
                new TomatoesThread(machine), new SlicerThread(machine)};
            for (Thread worker : workers) {
                worker.start();
            }
            boolean interrupted = false;
            for (Thread worker : workers) {
                while (true) {
                    try {
                        worker.join();
                        break;
                    } catch (InterruptedException e) {
                        interrupted = true;
                        machine.stopMachine();
                    }
                }
            }
            System.out.println("Done");
            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
