package Arrays;

public class TrappingRainBrute {
    public static void main(String[] args) {
        int[] arr = {0,1,0,2,1,0,1,3,2,1,2,1};
          int result = trap(arr);
        System.out.println(result);
    }
    public static int trap(int[] arr) {

        if (arr == null || arr.length == 0) {
            return 0;
        }

        int wholeWater=0;

        int n =  arr.length;

        int[] leftMax = new int[n];
        int[] rightMax = new int[n];
        leftMax[0]=arr[0];
        rightMax[0]=arr[n-1];

            for (int j = n-2; j > 0; j--) {
                rightMax[j] = Math.max(rightMax[j+1], arr[j]);
            }
            for (int j = 1; j < n-1; j++) {
                leftMax[j] = Math.max(leftMax[j-1], arr[j]);
            }

        for (int i = 1; i < n-1; i++) {
            wholeWater+=Math.min(leftMax[i],rightMax[i])-arr[i];
        }

        return wholeWater;
    }
}
