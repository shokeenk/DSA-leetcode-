import java.util.HashMap;
import java.util.Map;

public class TwoSum{
    public static void main(String[] args){
        int[] num = {2,7,11,15};
        int target = 9;

         int [] result = twoSumHashing (num, target);

        System.out.println("Indexes are "+ result[0] + " and " + result[1]);

        }

    // Creating a Hashmap and Passing the constructor to it , to use them inside
    public  static int [] twoSumHashing (int[] num, int target){

        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < num.length; i++) {

            // get the compliment using the target value
            int complement = target - num[i];

            // Search the Pair,  if found then we got our pair
            if(map.containsKey(complement)){
                return new int [] {map.get(complement), i };
            }
            // put element in the hashmap, to be searched further
            map.put(num[i], i);
        }
        throw new IllegalArgumentException("No two sum solution");
    }
    }
