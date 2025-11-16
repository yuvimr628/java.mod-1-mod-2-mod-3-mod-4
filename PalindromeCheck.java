import java.util.Scanner;
public class PalindromeCheck {
    public static void main(String[] args) {
        String str;
        try (Scanner sc = new Scanner(System.in)) {
            str = sc.nextLine();
        }
        String rev = new StringBuilder(str).reverse().toString();
        if (str.equals(rev)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}