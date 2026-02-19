package Arrays;

import java.util.HashSet;

public class FindDuplicate {
    public static void main (String[] args){
        int[] arr = { 1,2,3,2,4,};
        FindDuplicate obj = new FindDuplicate();
        int result = obj.getDuplicate(arr);
        System.out.println("Here is the duplicate number" + result);
    }
    public int getDuplicate (int[] arr){
        HashSet<Integer> set = new HashSet<>();
        for( int num : arr ){
            if (set.contains(num)) {
                return num;
            }
            set.add(num);
        }
        return -1;
    }
}
