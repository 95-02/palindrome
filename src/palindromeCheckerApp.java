import java.util.Scanner;

public class palindromeCheckerApp {

    public static boolean isPalindrome(String str, int start, int end) {

        // Base Condition
        if (start >= end)
            return true;

        // If characters do not match
        if (str.charAt(start) != str.charAt(end))
            return false;

        // Recursive call
        return isPalindrome(str, start + 1, end - 1);
    }

    public static void main(String[] args) {
        String str = "madam";
        boolean result = isPalindrome(str, 0, str.length() - 1);

        if (result)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}