package Revision;

public class PalindromeStr {
    public boolean isPalidrome(String s){
        int start = 0;
        int end = s.length()-1;
        while (start < end ) {
            if (s.charAt(start) != s.charAt(end)){
                return false;
            }
            start ++;
            end --;
        }
        return true;
    }
    public static void main (String[] args){
        String s = "madam";
        PalindromeStr obj = new PalindromeStr();
        System.out.println(obj.isPalidrome(s));

    }
}
