package Revision;

public class MajorityElement {
    public static void main(String[] args) {

        int[] arr = {3,2,3};

        MajorityElement obj = new MajorityElement();
        System.out.println(obj.MostOccurringElement(arr));
    }
    public int MostOccurringElement(int[] arr){
        int candidate = 0;
        int count = 0;

        for(int num : arr) {
            if (count == 0 ){
                candidate = num;
            }
            if (num == candidate){
                count++;
            }
            if (num != candidate){
                count--;
            }

        }
        return  candidate;
    }

}
