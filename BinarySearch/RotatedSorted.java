package BinarySearch;

public class RotatedSorted {
    public static void main ( String[] args){
        int[] arr = {4,5,6,7,0,1,2,3};
        int target = 0;
        RotatedSorted obj = new RotatedSorted();
        int result = obj.getElement(arr, target);
        System.out.println();

    }
    public int getElement (int[] arr, int target){

        for (int i = 0; i < arr.length ; i++){
            if(target == arr[i]){
                return i;
            }
        }
        return -1;
    }
}
