import java.util.*;

public class UseCase18TrainConsistMgmt {

    //  Linear Search Method
    static boolean searchBogie(String[] bogieIds, String searchId) {
        for (String id : bogieIds) {
            if (id.equals(searchId)) {
                return true;
            }
        }
        return false;
    }

    // Helper method for testing
    static void check(String testName, boolean actual, boolean expected) {
        if (actual == expected) {
            System.out.println(testName + " PASSED ✅");
        } else {
            System.out.println(testName + " FAILED ❌");
        }
    }

    //  Main Method
    public static void main(String[] args) {

        System.out.println("=========================================");
        System.out.println(" UC18 - Linear Search for Bogie IDs ");
        System.out.println("=========================================\n");

        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        String searchId = "BG309";

        // Display all bogies
        System.out.println("Available Bogie IDs:");
        for (String id : bogieIds) {
            System.out.print(id + " ");
        }

        // Search
        boolean found = searchBogie(bogieIds, searchId);

        // Result
        if (found) {
            System.out.println("\n\nBogie ID " + searchId + " FOUND ✅");
        } else {
            System.out.println("\n\nBogie ID " + searchId + " NOT FOUND ❌");
        }

        System.out.println("\n--- Running Test Cases ---");

        // ================= TEST CASES =================

        String[] arr = {"BG101","BG205","BG309","BG412","BG550"};

        check("testSearch_BogieFound",
            searchBogie(arr, "BG309"), true);

        check("testSearch_BogieNotFound",
            searchBogie(arr, "BG999"), false);

        check("testSearch_FirstElementMatch",
            searchBogie(arr, "BG101"), true);

        check("testSearch_LastElementMatch",
            searchBogie(arr, "BG550"), true);

        check("testSearch_SingleElementArray",
            searchBogie(new String[]{"BG101"}, "BG101"), true);
    }
}