
import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        // Number of digits and sum of digits
        int temp = n;
        int count = 0;
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;

            count++;
            sum = sum + digit;

            temp = temp / 10;
        }

        // Palindrome checking
        temp = n;
        int reverse = 0;

        while (temp > 0) {
            int digit = temp % 10;

            reverse = reverse * 10 + digit;

            temp = temp / 10;
        }

        // Prime checking
        int factors = 0;

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                factors++;
            }
        }

        System.out.println("Number of digits: " + count);
        System.out.println("Sum of digits: " + sum);

        if (factors == 2 && n > 1) {
            System.out.println("Prime: Yes");
        } else {
            System.out.println("Prime: No");
        }

        if (n == reverse) {
            System.out.println("Palindrome: Yes");
        } else {
            System.out.println("Palindrome: No");
        }
    }
}
