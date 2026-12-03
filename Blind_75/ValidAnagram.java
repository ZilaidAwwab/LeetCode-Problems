package Blind_75;

import java.util.HashMap;

public class ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        
        HashMap<Character, Integer> s1 = new HashMap<>();
        HashMap<Character, Integer> s2 = new HashMap<>();

        int n = s.length();
        for (int i = 0; i < n; i++) {
            s1.put(s.charAt(i), s1.getOrDefault(s.charAt(i), 0) + 1);
            s2.put(t.charAt(i), s2.getOrDefault(t.charAt(i), 0) + 1);
        }

        return s1.equals(s2);
    }
}
