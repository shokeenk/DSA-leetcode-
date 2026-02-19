package Revision;

public class PalindromeInt {
    public boolean isPalindrome(int num){
        int reverse = 0;
        int nums = num;
        while (num !=0){
            int digit = num%10;
            reverse = (reverse*10) + digit;
            num = num/10;
        }

        if (nums == reverse) {
            return true;
        }
        else {
            return false;
        }
    }
    public static void main(String[] args){
        int num = 121;
        PalindromeInt obj = new PalindromeInt();
        boolean result = obj.isPalindrome(num);
        System.out.println(result);
    }
}