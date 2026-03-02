public class PalindromeCheckerApp {

    // Public method exposed to outside
    public boolean checkPalindrome(String input) {

        // Normalize string
        String normalized = normalize(input);

        // Apply recursive logic
        return isPalindrome(normalized, 0, normalized.length() - 1);
    }

    // Private helper method for normalization
    private String normalize(String input) {
        return input
                .toLowerCase()
                .replaceAll("[^a-z0-9]", "");
    }

    // Private recursive method
    private boolean isPalindrome(String str, int start, int end) {

        // Base condition
        if (start >= end)
            return true;

        // Character mismatch
        if (str.charAt(start) != str.charAt(end))
            return false;

        // Recursive call
        return isPalindrome(str, start + 1, end - 1);
    }
}