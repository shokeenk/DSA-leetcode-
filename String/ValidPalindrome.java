package String;

public class ValidPalindrome {
    public static void main(String[] args) {
        String str = "AC3?e3c&a";

        if (checkPalindrome(str)) {
            System.out.println("Valid Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
    }

    // Optimized palindrome checker
    public static boolean checkPalindrome(String str) {
        int st = 0, end = str.length() - 1;

        while (st < end) {
            char left = str.charAt(st);
            char right = str.charAt(end);

            // Skip non-alphanumeric
            if (!Character.isLetterOrDigit(left)) {
                st++;
                continue;
            }
            if (!Character.isLetterOrDigit(right)) {
                end--;
                continue;
            }

            // Compare in lowercase
            if (Character.toLowerCase(left) != Character.toLowerCase(right)) {
                return false;
            }

            st++;
            end--;
        }

        return true;
    }
}

//code writtern by me

//package String;
//
//public class ValidPalindrome {
//    public static void main(String[] args) {
//
//
//        String str = "AC3?e3c&a";
//        int n = str.length();
//        int st = 0;
//        int end = n - 1;
//    }
//
//    public boolean checkPalindrome(String str, int st, int end) {
//        while (st < end) {
//            if (!toAlphaNum(str[st])) {
//                st++;
//                continue;
//            }
//            if (Character.isLetterOrDigit(str[end])) {
//                end--;
//                continue;
//            }
//            if (tolowercase(st) != tolowercase(end)) {
//                return false;
//            }
//            st++;
//            end--;
//
//        }
//        return true;
//    }
//
//    public boolean toAlphaNum() {
//        if ((ch >= '0' && ch <= '9') ||
//                (tolowercase(ch) >= 'a' && tolowercase(ch) <= 'z')) {
//
//            return true;
//        }
//        return false;
//    }
//}

