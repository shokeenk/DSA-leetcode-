//package String;
//
//import java.awt.List;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.Map;
//
//public class GroupAnagram {
//    public static void main(String[] args) {
//        String[] strs = {"eat","tea","tan","ate","nat","bat"};
//        System.out.println(groupAnagramsCategorizeByFrequency(strs));
//
//    }
////    public static List<List<String>> freqAna(String[] strs){
////        if (strs == null || strs.length == 0){
////            return new ArrayList<>();
////        }
////
////        Map<String,List <String> frequenceStringMap = new HashMap<>();
////
////            for(String str : strs){
////
////                String frequenceString = getFrequenceString(str);
////
////            if(frequenceStringMap.containsKey(frequenceString)){
////                frequenceStringMap.get(frequenceString).add(str);
////            }
////            else{
////
////                List<String> stringList= new ArrayList<>();
////                stringList.add(str);
////                frequenceStringMap.put(frequenceString, stringList);
////            }
////        }
////
////
////       return new ArrayList<>(frequenceStringMap.values());
////    }
//public List<List<String>> groupAnagramsCategorizeByFrequency(String[] strs) {
//
//    // Check for empty inputs
//    if (strs == null || strs.length == 0) {
//        return new ArrayList<>();
//    }
//
//    Map<String, List<String>> frequencyStringsMap = new HashMap<>();
//
//    for (String str : strs) {
//        String frequencyString = getFrequencyString(str);
//
//        // If the frequency string is present, add the string to the list
//        if (frequencyStringsMap.containsKey(frequencyString)) {
//            frequencyStringsMap.get(frequencyString).add(str);
//        }
//        else {
//            // else create a new list
//            List<String> strList = new ArrayList<>();
//            strList.add(str);
//            frequencyStringsMap.put(frequencyString, strList);
//        }
//    }
//
//    return new ArrayList<>(frequencyStringsMap.values());
//}
//
//}
