package Arrays;

// Brute force

public class Sum3 {
    public static void main(String[] args) {

        int [] arr1 = {-1,0,1,2,-1,4};
        int target = 0;
        threeSum(arr1, target);

    }
    public static void  threeSum(int[] arr1, int target) {

        boolean found = false;
        for (int i = 0; i < arr1.length-2; i++) {
            for (int j = i + 1; j < arr1.length-1; j++) {
                for (int k = j + 1; k < arr1.length; k++) {
                    if (arr1[i] + arr1[j] + arr1[k] == target) {
                        System.out.println("Indexes : " + i +", "+ j +", "+ k +
                                "Values : " + arr1[i] + ", " + arr1[j] + ", " + arr1[k]);

                        found = true;

                    }
                    }
                }
            }
        if (!found) {
            System.out.println("not found");
        }
    }
}
