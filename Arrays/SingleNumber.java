package Arrays;

public class SingleNumber {
    public static void main(String[] args) {
        int[] nums = {1,4,4,2,1,};
        SingleNumber obj = new SingleNumber();
        int result = obj.getNumber(nums);
        System.out.println("Here is the number " + result );
    }
    public int getNumber(int[] nums){
        int result = 0;
        for(int num : nums){
            result = result ^ num;
        }
        return result;
    }

}
