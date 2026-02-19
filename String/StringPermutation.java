//package String;
//
//public class StringPermutation {
//    public static void  main ( String[] args ){
//        String s1 = "ab";
//        String s2 = "eidbaooo";
//    }
//    public Boolean getPermutation (String s1, String s2){
//        class Solution {
//            public boolean checkInclusion(String s1, String s2) {
//                if (s1.length() > s2.length()) return false;
//
//                int[] freq1 = new int[26];
//                int[] freq2 = new int[26];
//
//                for (char c : s1.toCharArray())
//                    freq1[c - 'a']++;
//
//                int windowSize = s1.length();
//
//                for (int i = 0; i < s2.length(); i++) {
//                    freq2[s2.charAt(i) - 'a']++;  // add right char
//
//                    if (i >= windowSize)
//                        freq2[s2.charAt(i - windowSize) - 'a']--; // remove left char
//
//                    if (i >= windowSize - 1 && matches(freq1, freq2))
//                        return true;
//                }
//
//                return false;
//            }
//
//            private boolean matches(int[] a, int[] b) {
//                for (int i = 0; i < 26; i++)
//                    if (a[i] != b[i]) return false;
//                return true;
//            }
//        }
//
//    }
//}
