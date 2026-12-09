
public class StringPalindrome {

    public static void main(String[] args) {

        String str = "Madam";

        String cleaned = str.replaceAll(
            "[^a-zA-Z0-9]", ""
        ).toLowerCase();

        int left = 0;
        int right = cleaned.length() - 1;

        boolean isPalindrome = true;

        while (left < right) {

            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                isPalindrome = false;
                break;
            }

            left++;
            right--;
        }

        if (isPalindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
