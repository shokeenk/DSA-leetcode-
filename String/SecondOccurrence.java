package String;

import java.util.*;

public class SecondOccurrence {
    // aababc
    public static void main(String[] args){
//        String str = new String("aabac");
        String str = "aababc";
        FindOccurrence(str);
//        char result = FindOccurrence(str);
//        System.out.println(result + " is the second most occurred character in the given string.");
    }

    public static void FindOccurrence(String str){
        HashMap<Character, Integer> map = new HashMap<>();
        for(char ch: str.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

//        for(int f : map.values()) {
        for(Map.Entry<Character, Integer>entry : map.entrySet()){
            int f = entry.getValue();
            if (f > max) {
                secondMax = max;
                max = f;
            } else if (f > secondMax && f < max) {
                secondMax = f;
            }
        }
        for(Map.Entry<Character, Integer>entry : map.entrySet()){
            if(entry.getValue() == secondMax){
                System.out.println("Second most occurring char is " + entry.getKey() + " occuring " + secondMax + " times!");
                break;
            }
//            else{
//                System.out.println("second most occurring char not found!");
//            }
        }

    }
}
