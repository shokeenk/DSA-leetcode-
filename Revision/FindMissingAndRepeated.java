package Revision;

import java.util.Arrays;

public class FindMissingAndRepeated {
    public int[] missingRepeated(int[][] arr){
        int repeated = 0;
        int missing = 0;
        int count = 0;
        int n = arr.length;
        int total = n * n;
        int [] freq = new int[total+1];
        for(int i = 0; i<n; i++){
            for (int j = 0; j < n;j++){
             freq [i][j]++;
            }
            }
        }
        for (int i = 0; i<arr.length; i ++){
            if (count == 0 ){
                missing = count;
            }
            if (count == 1){
                repeated = count;
            }
        }
        return int[] freq{repeated,missing};
    }
    public static void main (String[] args){
        int[][] arr = {{1,3},{2,2}};
        FindMissingAndRepeated obj = new FindMissingAndRepeated();
        System.out.println(Arrays.toString(obj.missingRepeated(arr)));
    }
}
