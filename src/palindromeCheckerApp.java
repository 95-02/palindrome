public class palindromeCheckerApp {

    public static void main(String[] args) {

        String input = "A man a plan a canal Panama";


        PalindromeStrategy strategy = new StackStrategy();
        // PalindromeStrategy strategy = new DequeStrategy();

        PalindromeChecker checker = new PalindromeChecker(strategy);

        boolean result = checker.checkPalindrome(input);

        System.out.println(result ? "Palindrome" : "Not Palindrome");

        // Switch strategy at runtime
        checker.setStrategy(new DequeStrategy());
        result = checker.checkPalindrome(input);

        System.out.println("Using DequeStrategy: " +
                (result ? "Palindrome" : "Not Palindrome"));
    }
}