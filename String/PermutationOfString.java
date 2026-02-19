package String;

import java.util.Arrays;

public class PermutationOfString {
    public static void main (String[] args){

       String str1 = "ab";
       String str2 = "eidbaooo";

       boolean result = combination(str1, str2);
        System.out.println(result);
    }
    public static boolean combination (String str1, String str2){
        int s1 [] = new int[26];
        int s2 [] =  new int[26];
        int n = str1.length();
        int m = str2.length();

        for(int i = 0; i<n;i++){
           s1 [str1.charAt(i) - 'a']++;
        }
        for (int i = 0; i<m; i++){
            s2 [str2.charAt(i) - 'a']++;

            if (i>=n){
                s2 [str2.charAt(i-n) - 'a']--;
            }
            if(Arrays.equals(s1,s2)){
                return true;
            }

        }
        return false;
    }
}
