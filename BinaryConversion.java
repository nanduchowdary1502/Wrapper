import java.util.Scanner;

public class BinaryConversion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number between 1 and 255: ");
        int number = scanner.nextInt();

        String binaryString = Integer.toBinaryString(number);

        // Pad with leading zeros so the result is always 8 digits
        while (binaryString.length() < 8) {
            binaryString = "0" + binaryString;
        }

        System.out.println(binaryString);

        scanner.close();
    }
}
