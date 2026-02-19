package Revision;

public class MaximumElement {
    public static  void main (String[] args){
        int [] arr = {10,2,3,6,4,5,6,3,7};
        System.out.println(MostOccurringElement(arr));
    }
    public static int MostOccurringElement(int [] arr){
        int max = arr[0];
        for(int i = 0 ; i < arr.length;i++){
           if(max< arr[i]){
                max = arr[i];
           }
        }
        return max;
    }
}
