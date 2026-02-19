public class DuplicateBruteForce {
    public static void main (String[] args) {
        int[] arr = {1, 2, 3, 1};
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j= i+1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println("Duplicate number Found at Indexes" + i + " and " + j);
                    found = true;
                }

            }
        }
        if (!found) {
            System.out.println("No Duplicate found");
        }
    }
    }

