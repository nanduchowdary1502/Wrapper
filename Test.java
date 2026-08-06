public class Test {
    public static void main(String[] args) {
        int number = Integer.parseInt(args[0]);

        String binary = Integer.toBinaryString(number);
        String octal = Integer.toOctalString(number);
        String hex = Integer.toHexString(number);

        System.out.println("Given Number :" + number);
        System.out.println("Binary equivalent :" + binary);
        System.out.println("Octal equivalent :" + octal);
        System.out.println("Hexadecimal equivalent :" + hex);
    }
}
