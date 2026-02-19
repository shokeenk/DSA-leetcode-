public class ProductOfArrayExSelf {
    public static void main(String[] args) {

        int []nums = {2,1,3,4};

        int[] result = productOf(nums);
        for (int value : result){
            System.out.print(value + " ");
        }

    }
    public static int[] productOf(int[] nums){

        int[] left = new int[nums.length];
        int[] right = new int[nums.length];

        left[0] = 1;

        for (int i = 1; i < nums.length ; i++) {
            left[i] = nums[i-1] * left[i-1];
        }

        right [nums.length -1] = 1;
        for (int i =  nums.length-2 ;i>=0; i--) {
            right[i] = nums[i+1] * right[i+1];
        }
        int [] ans = new int[nums.length];
        for (int i = 0; i < nums.length ; i++) {
            ans[i] = right[i] * left [i];
        }
        return ans;
    }
}
