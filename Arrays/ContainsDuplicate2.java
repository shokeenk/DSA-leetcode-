import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate2 {
    public static void main(String[] args) {
        int [] nums = {1,2,3,1};

        boolean found = false;

        ContainsDuplicate2 obj = new ContainsDuplicate2();
        boolean result = obj.duplicate(nums);
        System.out.println(result);

    }
    public boolean duplicate(int [] nums){
        Set<Integer> intSet = new HashSet<>();
        for (int num  : nums){
            if(intSet.contains(num)){
                 return true;
            }

            intSet.add(num);

            }
        return false;
        }
 }

