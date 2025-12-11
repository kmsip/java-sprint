package sprint;

public class RecursivePalindrome {
    public boolean isPalindrome(String str) {

        if (str == null) {
            return false;
        }

        str = str.replaceAll("[^A-Za-z0-9]", "").toLowerCase();

        if (str.length() <= 1) { // kui pole char-e või on ainult 1
            return true;
        }

        return isPalindromeHelper(str, 0, str.length() - 1); // siin defineerid alguse ja lõpu
    }

    private boolean isPalindromeHelper(String str, int start, int end) {

        if (start >= end) { // kui saab keskel kokku - palindroom
            return true;
        }
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }

        return isPalindromeHelper(str, start + 1, end - 1); // siin lisad algusesse ja võtad lõpust, et keskele edasi
                                                            // liikuda

    }

}
