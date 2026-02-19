package Arrays;
public class MajorityElement {
    public static void main (String[] args){
        int[] nums = {2,2,1,1,1,2,2};
        System.out.println("Majority Element is " + mostOccuring(nums));
    }
    public static int mostOccuring(int[] nums){

        int majority = nums[0];
        int vote = 1;
        
        for (int i = 1; i < nums.length; i++) {
            if(vote == 0){
                majority = nums[i];
                vote ++;
            } else if (majority == nums[i]){
                vote ++;
            }
            else {
                vote --;
            }

        }
        return majority;
    }
}
