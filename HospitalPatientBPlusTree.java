public import java.util.*;

public class HospitalPatientBPlusTree {

    // Simulating B+ Tree leaf storage using TreeSet
    private TreeSet<Integer> patientIDs;

    public HospitalPatientBPlusTree() {
        patientIDs = new TreeSet<>();
    }

    // Insert patient ID
    public void insert(int id) {
        patientIDs.add(id);
    }

    // Search patient ID
    public boolean search(int id) {
        return patientIDs.contains(id);
    }

    // Range Search
    public void rangeSearch(int startID, int endID) {
        System.out.println("\nPatient Records in Range [" + startID + " - " + endID + "]");

        SortedSet<Integer> range =
                patientIDs.subSet(startID, true, endID, true);

        for (Integer id : range) {
            System.out.print(id + " ");
        }
        System.out.println();
    }

    // Sequential Leaf Traversal
    public void traverseLeaves() {
        System.out.println("Sequential Leaf Node Traversal:");

        for (Integer id : patientIDs) {
            System.out.print(id + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        HospitalPatientBPlusTree hospitalDB =
                new HospitalPatientBPlusTree();

        int[] patientIDs = {
                5001, 5005, 5010, 5015,
                5020, 5025, 5030, 5035
        };

        // Insert records
        for (int id : patientIDs) {
            hospitalDB.insert(id);
        }

        System.out.println("Patient IDs inserted successfully.");

        // Traverse leaf nodes
        hospitalDB.traverseLeaves();

        // Search operation
        int searchID = 5020;
        if (hospitalDB.search(searchID)) {
            System.out.println("\nPatient ID "
                    + searchID + " found.");
        } else {
            System.out.println("\nPatient ID "
                    + searchID + " not found.");
        }

        // Range Search
        hospitalDB.rangeSearch(5005, 5025);
    }
} {
    
}
