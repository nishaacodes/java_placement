
import java.util.Scanner;

class BinaryAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        long a = sc.nextLong();

        System.out.print("Enter second binary number: ");
        long b = sc.nextLong();

        // Binary addition
        long sum = 0;
        int carry = 0, power = 1;

        while (a > 0 || b > 0 || carry > 0) {
            int d1 = (int)(a % 10);
            int d2 = (int)(b % 10);

            int s = d1 + d2 + carry;

            sum = sum + (s % 2) * power;
            carry = s / 2;

            a = a / 10;
            b = b / 10;
            power = power * 10;
        }

        System.out.println("Binary sum = " + sum);

        // Binary to octal
        long octal = 0;
        power = 1;

        while (sum > 0) {
            int value = 0;
            int p = 1;

            for (int i = 0; i < 3 && sum > 0; i++) {
                value += (sum % 10) * p;
                p *= 2;
                sum = sum / 10;
            }

            octal = octal + value * power;
            power = power * 10;
        }

        System.out.println("Octal sum = " + octal);
    }
}
