
import java.util.Scanner;

class Student {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int total = 0;

        for (int i = 0; i < 5; i++) {
            int marks = sc.nextInt();
            total = total + marks;
        }

        float average = total / 5.0f;

        System.out.println("Student Name: " + s);
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);

        if (average >= 85) {
            System.out.println("Grade A");
        }
        else if (average >= 70) {
            System.out.println("Grade B");
        }
        else if (average >= 50) {
            System.out.println("Grade C");
        }
        else {
            System.out.println("Fail");
        }
    }
}
