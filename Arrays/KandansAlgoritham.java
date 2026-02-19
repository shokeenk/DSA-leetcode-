package Arrays;

import java.util.Arrays;

public class KandansAlgoritham {
    public static void main ( String[] args){
        int num[] = {-2,1,-3,4,-1,2,1,-5,4};
        maximumSubarray(num);


    }
    public static int[] maximumSubarray(int num[]) {

        int currentSum = 0;
        int maxSum = num[0];
        int start = 0, end = 0, tempStart = 0;


        for (int i = 0; i < num.length; i++) {
            currentSum += num[i];
            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = tempStart;
                end = i;
            }
            if (currentSum < 0) {
                currentSum = 0;
                tempStart = i + 1;
            }



        }
        int[] subarray = Arrays.copyOfRange(num, start, end + 1);
        System.out.println("Maximum Subarray Sum = " + maxSum);
        System.out.println("Maximum Subarray = " + Arrays.toString(subarray));

        return subarray;

    }


}
