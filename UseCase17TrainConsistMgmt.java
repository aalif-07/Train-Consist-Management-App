import java.util.*;

public class UseCase17TrainConsistMgmt {

    // Sorting method
    static void sortBogieNames(String[] bogies) {
        Arrays.sort(bogies);
    }

    // Helper method to check result
    static void check(String testName, String[] actual, String[] expected) {
        if (Arrays.equals(actual, expected)) {
            System.out.println(testName + " PASSED ✅");
        } else {
            System.out.println(testName + " FAILED ❌");
            System.out.println("Expected: " + Arrays.toString(expected));
            System.out.println("Actual:   " + Arrays.toString(actual));
        }
    }

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println(" UC17 - Sort Bogie Names Using Arrays.sort()");
        System.out.println("==========================================\n");

        String[] bogies = {"Sleeper", "AC Chair", "First Class", "General", "Luxury"};

        // Original
        System.out.println("Original Bogie Names:");
        System.out.println(Arrays.toString(bogies));

        // Sort
        sortBogieNames(bogies);

        // Sorted
        System.out.println("\nSorted Bogie Names (Alphabetical):");
        System.out.println(Arrays.toString(bogies));

        System.out.println("\nUC17 sorting completed...\n");

        // ================= TEST CASES =================

        check("testSort_BasicAlphabeticalSorting",
            new String[]{"Sleeper","AC Chair","First Class","General","Luxury"},
            new String[]{"AC Chair","First Class","General","Luxury","Sleeper"}
        );

        String[] t1 = {"Luxury","General","Sleeper","AC Chair"};
        sortBogieNames(t1);
        check("testSort_UnsortedInput", t1,
            new String[]{"AC Chair","General","Luxury","Sleeper"}
        );

        String[] t2 = {"AC Chair","First Class","General"};
        sortBogieNames(t2);
        check("testSort_AlreadySortedArray", t2,
            new String[]{"AC Chair","First Class","General"}
        );

        String[] t3 = {"Sleeper","AC Chair","Sleeper","General"};
        sortBogieNames(t3);
        check("testSort_DuplicateBogieNames", t3,
            new String[]{"AC Chair","General","Sleeper","Sleeper"}
        );

        String[] t4 = {"Sleeper"};
        sortBogieNames(t4);
        check("testSort_SingleElementArray", t4,
            new String[]{"Sleeper"}
        );
    }
}