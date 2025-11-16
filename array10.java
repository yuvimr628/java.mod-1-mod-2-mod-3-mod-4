import java.util.Scanner;
public class array10 {
            public static void main(String[] args) {
                        int[] numbers = new int[10];
                        for (int i = 0; i < 10; i++) {
                                    numbers[i] = i + 1;
                        }
                        System.out.print("Select an index (0-9) to check if the number is positive or negative: ");
                        try (Scanner scanner = new Scanner(System.in)) {
                                    int index = scanner.nextInt();

                                    if (index < 0 || index > 9) {
                                                System.out.println("Invalid index selected.");
                                    } else {
                                                int selectedNumber = numbers[index];
                                                if (selectedNumber > 0) {
                                                            System.out.println("The number " + selectedNumber + " is positive.");
                                                } else if (selectedNumber < 0) {
                                                            System.out.println("The number " + selectedNumber + " is negative.");
                                                } else {
                                                            System.out.println("The number is zero.");
                                                }
                                    }
                        }
            }
}
