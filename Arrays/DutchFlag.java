package Arrays;

import java.util.Arrays;

public class DutchFlag {
    public static void main(String[] args) {
        int[] nums = {1, 1, 0, 2, 0, 1, 2, 2, 0};
        System.out.println("The Sorted Array: " + (Arrays.toString(sortingNum(nums))));
    }

    public static int[] sortingNum(int[] nums) {
        int start = 0;
        int middle = 0;
        int end = nums.length - 1;
        while (middle <= end) {

            switch (nums[middle]) {
                case 0:
                    swap(nums, start, middle);
                    start++;
                    middle++;
                    break;
                case 1:
                    middle++;
                    break;
                case 2:
                    swap(nums, middle, end);
                    end--;
                    break;
            }
        }
        return nums;
    }
    private static void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}