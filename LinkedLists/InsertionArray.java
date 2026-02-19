package LinkedLists;

import java.util.Arrays;

public class InsertionArray {
    public static void main (String args[]){
        int arr[] = {1,3,5,6,10,15};
        int target = 9;
        int pos = arr[3];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == pos) {
                pos = target;
            }
            for (int j = 0; j <arr.length ; j++) {
                arr[j] = arr[j+1];
            }

        }
        System.out.println(Arrays.toString(arr));
    }

}
