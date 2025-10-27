package work;

import java.util.HashSet;

public class Permutator {
    boolean areCopiesAllowed;

    // Constructor
    public Permutator(boolean areCopiesAllowed) {
        this.areCopiesAllowed = areCopiesAllowed;
    }

    public static void main(String[] args) {
        // Example: change true/false to include or exclude duplicates
        Permutator obj = new Permutator(false);
        String result = obj.findPermutations("aabc");
        System.out.println(result);
    }

    public  String findPermutations(String arguments) {
        // base condition — return string if single char
        if (arguments.length() == 1) {
            return arguments;
        }

        String result = "";
        // Use a set to avoid duplicates if copies not allowed
        HashSet<Character> used = new HashSet<>();

        for (int i = 0; i < arguments.length(); i++) {
            char firstChar = arguments.charAt(i);

            // skip duplicate characters if copies are not allowed
            if (!areCopiesAllowed && used.contains(firstChar)) {
                continue;
            }
            used.add(firstChar);

            String restOfWord = arguments.substring(0, i) + arguments.substring(i + 1);
            String temp = findPermutations(restOfWord);
            result += "," + combineCharWithItems(firstChar, temp);
        }

        // remove leading comma
        return result.startsWith(",") ? result.substring(1) : result;
    }

    // combines a character with all items in a comma-separated list
    public String combineCharWithItems(char first, String items) {
        String[] list = items.split(",", -1);
        String result = "";

        for (String s : list) {
            result += "," + first + s;
        }

        return result.startsWith(",") ? result.substring(1) : result;
    }
}