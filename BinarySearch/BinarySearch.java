package BinarySearch;

import javax.lang.model.element.Element;

public class BinarySearch {
    public static void main(String[] args) {

        int[] arr = {10,20,30,40,50,60};
        int key = 30;

        BinarySearch obj = new BinarySearch();
        int result = obj.search(arr,key);
        if (result == -1 ){
            System.out.println("Element not found");
        }
        else {
            System.out.print("Element found " + result);
        }
    }
    public int search(int[] arr, int key){
        int low = 0;
        int high = arr.length-1;

        while ( (low <= high) ){
            int mid = low + (high - low) / 2;

            if (arr[mid] == key){
                return mid;
            }
            else if (arr[mid] < key) {
                 low = mid+1;
            }
            else if (arr[mid] > key){
                high = mid-1;
            }
        }

        return -1;
    }
}
