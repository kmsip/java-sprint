package sprint;

public class PalindromeChecker {
    public static boolean isPalindrome(String input) {
        String cleaned = input.replaceAll("[^A-Za-z0-9]", "").toLowerCase();// võtab kõik kirjavahemärgid ja tühikud ära
        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;

    }

}
