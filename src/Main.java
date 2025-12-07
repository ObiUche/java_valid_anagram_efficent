import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Main
{

    // 2ms
    public static boolean isAnagramSpeed1(String s, String t){
        if (s.length() != t.length()) return false;

        int[] freq = new int[26];
        int len = s.length();

        for (int i = 0; i < len; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Early exit during decrement
        for (int i = 0; i < len; i++) {
            int idx = t.charAt(i) - 'a';
            if (freq[idx] == 0) return false;
            freq[idx]--;
        }

        return true;
    }


    // 6ms
    public static boolean isAnagramSpeed(String s , String t){
        // 1. Early exit: different lengths can't be anagrams
        if (s.length() != t.length()) return false;

        // 2. Character frequency array (26 for lowercase English letters)
        int[] charCount = new int[26];

        // 3. Single pass: count s characters, decrement t characters
        for (int i = 0; i < s.length(); i++) {
            charCount[s.charAt(i) - 'a']++;
            charCount[t.charAt(i) - 'a']--;
        }

        // 4. Check if all counts are zero
        for (int count : charCount) {
            if (count != 0) return false;
        }

        return true;
    }


    //96ms
    public static boolean isAnagram(String s , String b){
       String[] array1 = new String[s.length()];
       String[] array2 = new String[b.length()];
       array1 = s.split("");
       array2 = b.split("");

       List<String> sorted = Arrays.stream(array1).sorted().toList();
       List<String> sorted2 = Arrays.stream(array2).sorted().toList();

       return sorted2.equals(sorted);

       

    }

    public static void main(String[] args) {

        //System.out.println(isAnagram("radcecar", "carrace"));
        System.out.println(isAnagramSpeed1("racecar", "carrace"));


    }
}
