import java.util.*;
public class MyString {
            public static void main(String[] args) {
            try (Scanner sc = new Scanner(System.in)) {
                String a = sc.next();
                System.out.println(a);
                System.out.println(a.toUpperCase());
                System.out.println(a.toLowerCase());
                String reversed = "";
                for (int i = a.length() - 1; i >= 0; i--) {
                    reversed += a.charAt(i);
                }
                System.out.println(reversed);
            }
            }
}