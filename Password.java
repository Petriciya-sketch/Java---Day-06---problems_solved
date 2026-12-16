
import java.util.Scanner;

class Password {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter password:");
        String password = sc.nextLine();

        int digit = 0;
        int upper = 0;

        for (int i = 0; i < password.length(); i++) {

            char ch = password.charAt(i);

            if (ch >= '0' && ch <= '9') {
                digit++;
            }

            if (ch >= 'A' && ch <= 'Z') {
                upper++;
            }
        }

        if (password.length() >= 8 && digit > 0 && upper > 0) {
            System.out.println("Valid Password");
        }
        else {
            System.out.println("Invalid Password");
        }
    }
}
