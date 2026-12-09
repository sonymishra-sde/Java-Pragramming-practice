
public class ReverseString {

    public static void main(String[] args) {

        String str = "Cognizant";

        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {

            reversed += str.charAt(i);
        }

        System.out.println("Reversed string: " + reversed);
    }
}
