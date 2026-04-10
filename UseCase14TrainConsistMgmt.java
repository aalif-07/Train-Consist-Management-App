import java.util.*;
import java.util.stream.Collectors;

class UseCase14TrainConsistMgmt {

    static class InvalidCapacityException extends Exception {
        public InvalidCapacityException(String message) {
            super(message);
        }
    }

    static class PassengerBogie {
        String type;
        int capacity;

        PassengerBogie(String type, int capacity) throws InvalidCapacityException {
            if (capacity < 0) {
                throw new InvalidCapacityException("Capacity cannot be negative");
            }
            this.type = type;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return type + " - " + capacity;
        }
    }

    public static void main(String[] args) {

        System.out.println("===============================================");
        System.out.println(" UC14 - Train Consist Management ");
        System.out.println("===============================================\n");

        List<PassengerBogie> bogies = new ArrayList<>();

        try {
            for (int i = 0; i < 100000; i++) {
                bogies.add(new PassengerBogie("Passenger", i % 100));
            }
        } catch (InvalidCapacityException e) {
            System.out.println(e.getMessage());
        }

        long startLoop = System.nanoTime();

        List<PassengerBogie> loopResult = new ArrayList<>();
        for (PassengerBogie b : bogies) {
            if (b.capacity > 60) {
                loopResult.add(b);
            }
        }

        long endLoop = System.nanoTime();
        long loopTime = endLoop - startLoop;

        long startStream = System.nanoTime();

        List<PassengerBogie> streamResult = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());

        long endStream = System.nanoTime();
        long streamTime = endStream - startStream;

        System.out.println("Loop Result Size   : " + loopResult.size());
        System.out.println("Stream Result Size : " + streamResult.size());

        System.out.println("\nLoop Time   : " + loopTime + " ns");
        System.out.println("Stream Time : " + streamTime + " ns");

        boolean testLoopFiltering = loopResult.stream()
                .allMatch(b -> b.capacity > 60);

        boolean testStreamFiltering = streamResult.stream()
                .allMatch(b -> b.capacity > 60);

        boolean testResultsMatch = loopResult.size() == streamResult.size();

        boolean testExecutionTime = loopTime > 0 && streamTime > 0;

        boolean testLargeDataset = !loopResult.isEmpty() && !streamResult.isEmpty();

        System.out.println("\n--- TEST RESULTS ---");
        System.out.println("Loop Filtering Correct?     : " + testLoopFiltering);
        System.out.println("Stream Filtering Correct?   : " + testStreamFiltering);
        System.out.println("Results Match?              : " + testResultsMatch);
        System.out.println("Execution Time Valid?       : " + testExecutionTime);
        System.out.println("Large Dataset Processed?    : " + testLargeDataset);
    }
}