import java.util.Arrays;

public class LongestConsecutive {
    public static void main(String[] args) {
        int [] nums = {100,4,200,1,3,2};

        Arrays.sort(nums);

        for (int i = 0; i < nums.length ; i++) {
            if(nums[i+1]-nums[i]>1){
                for (int j = 0; j < nums[i] ; j++) {
                    System.out.println(Arrays.toString(nums));
                }
                break;
            }
        }
    }
}
