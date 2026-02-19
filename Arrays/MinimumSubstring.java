package Arrays;

public class MinimumSubstring {
    public String substring(String s1, String s2){

        if(s2.length()>s1.length()){
            return "";
        }
        for (int i = 0; i < s1.length(); i = i + s2.length()) {
            if (s1[i] == s2){
                return s1[i];
            }
        }
        for (int i = 0; i < s1.length(); i =  i + 2) {
            if (s1.charAt(i) == s2){
                return s1.charAt(i);
            }
        }
        return "";

    }
    public static void main (String[] args){
        String s1 = "ADOBECODEBANC";
        String s2 = "ABC";

        MinimumSubstring obj = new MinimumSubstring();
        String result = obj.substring(s1, s2);
        System.out.println(result);
    }
}
