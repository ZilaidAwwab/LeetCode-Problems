package Blind_75;

import java.util.ArrayList;
import java.util.List;

public class EncodeDecodeString {
    public String encode(List<String> strs) {
        if (strs.isEmpty()) return "";
        // 2(5,5,)HelloWorld
        StringBuilder size = new StringBuilder();
        StringBuilder strings = new StringBuilder();
        size.append(strs.size());
        size.append("(");
        for (String str : strs) {
            size.append(str.length());
            size.append(",");
            strings.append(str);
        }
        size.append(")");

        StringBuilder result = new StringBuilder();
        result.append(size);
        result.append(strings);
        result.append("/");

        return result.toString();
    }
    
    public List<String> decode(String str) {
        if (str.length() == 0) return new ArrayList<String>();
        // 2(5,5,)HelloWorld
        int len = computeLength(str);
        List<Integer> sizes = extractSizes(str);

        List<String> strs = new ArrayList<>(len);
        int left = 0;
        int range = 0;
        int right = 0;
        
        for (int i = 0; i < len; i++) {
            left = left + sizes.get(i);
            range = sizes.get(i + 1);
            right = left + range;

            // If a String is "" this substring handles that too gracefully by adding a ""
            strs.add(str.substring(left, right));
        }
        return strs;
    }

    private int computeLength(String str) {
        int endIndex = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '(') {
                endIndex = i; 
                break;
            }
        }
        return Integer.parseInt(str.substring(0, endIndex));
    }

    private List<Integer> extractSizes(String str) {
        int startIndex = 0;
        int endIndex = 0;
        List<Integer> sizes = new ArrayList<>();

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == '(' && startIndex == 0) startIndex = i;
            if (str.charAt(i) == ')' && endIndex == 0) {
                endIndex = i;
                break;
            }
        }

        // This is the first index where we have to start traversing the string
        // So, we can avoid unnecessary iteration over the string
        sizes.add(endIndex + 1);

        // We get "(5, 5," and we want "5, 5" so with start is +1 and end is -1
        String size = str.substring(startIndex + 1, endIndex - 1);
        String[] parts = size.split(",");
        for (String part : parts) sizes.add(Integer.parseInt(part));
        return sizes;
    }
}
