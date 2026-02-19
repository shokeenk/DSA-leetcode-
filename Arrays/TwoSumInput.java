import java.util.NoSuchElementException;

// we dont have to store the array
public class TwoSumInput {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int sum = arr[right] + arr[left];
            if (sum == target) {
                System.out.println(" Here is the two sum solution :" + arr[right] + " " + arr[left]);
                return;
            } else if (sum > target) {
                right--;
            } else {
                left++;
            }

        }
            throw  new NoSuchElementException ("No Solution found");



    }
}
