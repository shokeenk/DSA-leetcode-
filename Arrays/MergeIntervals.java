package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MergeIntervals {
    public static void main(String[] args) {

        int [] [] intervals = {{1,3},{8,10},{2,6},{15,18}};
        MergeIntervals obj = new MergeIntervals();
        int [] [] result = obj.checkIntervals(intervals);
        System.out.println(Arrays.deepToString(result));

    }
    public  int[] [] checkIntervals(int[] [] intervals){

        Arrays.sort(intervals, Comparator.comparingInt(i -> i[0] ));

        List<int [] > result = new ArrayList<>();

        int[] newIntervals = intervals[0];

        for (int[] interval : intervals){
            result.add(newIntervals);

            if(interval[0] <= newIntervals[1]){
                newIntervals[1] = Math.max(interval[1], newIntervals[1]);
            }
            else {
                newIntervals = interval;
                result.add(newIntervals);

            }
        }
        return result.toArray(new int [result.size()][]);
    }
}
