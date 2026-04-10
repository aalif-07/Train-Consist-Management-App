import java.util.*;
import java.util.stream.Collectors;

public class UC13_PerformanceComparison {

    // Bogie model
    static class Bogie {
        String type;
        int capacity;

        Bogie(String type, int capacity) {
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
        System.out.println(" UC13 - Performance Comparison (Loops vs Streams)");
        System.out.println("===============================================\n");

        List<Bogie> bogies = new ArrayList<>();
        for (int i = 0; i < 100000; i++) {
            bogies.add(new Bogie("Type" + (i % 5), (i % 100)));
        }

        long startLoop = System.nanoTime();

        List<Bogie> loopResult = new ArrayList<>();
        for (Bogie b : bogies) {
            if (b.capacity > 60) {
                loopResult.add(b);
            }
        }

        long endLoop = System.nanoTime();
        long loopTime = endLoop - startLoop;

        long startStream = System.nanoTime();

        List<Bogie> streamResult = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());

        long endStream = System.nanoTime();
        long streamTime = endStream - startStream;

        System.out.println("Loop Result Size   : " + loopResult.size());
        System.out.println("Stream Result Size : " + streamResult.size());

        System.out.println("\nLoop Time   : " + loopTime + " ns");
        System.out.println("Stream Time : " + streamTime + " ns");

        boolean loopValid = loopResult.stream().allMatch(b -> b.capacity > 60);

        boolean streamValid = streamResult.stream().allMatch(b -> b.capacity > 60);

        boolean sameSize = loopResult.size() == streamResult.size();

        boolean validTime = loopTime > 0 && streamTime > 0;

        System.out.println("\n--- TEST RESULTS ---");
        System.out.println("Loop Filtering सही है?        : " + loopValid);
        System.out.println("Stream Filtering सही है?      : " + streamValid);
        System.out.println("Results Match?                : " + sameSize);
        System.out.println("Execution Time Valid?         : " + validTime);
    }
}