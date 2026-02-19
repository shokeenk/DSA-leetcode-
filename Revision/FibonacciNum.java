package Revision;

public class FibonacciNum {
    public boolean series(int[] arr){
        if (arr.length < 3){
            return false;
        }
        for (int i = 2 ; i < arr.length; i= i+2){
            if (arr[i] != arr[i - 2] + arr[i - 1]) {
                return false;
            }
        }
        return true;
    }
    public static void main (String[] args){
        int[] arr = {1,1,2,3,5,8,13};
        FibonacciNum obj = new FibonacciNum();
        boolean result = obj.series(arr);
        System.out.println(result);
    }
}
