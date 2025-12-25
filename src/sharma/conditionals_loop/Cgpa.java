package sharma.conditionals_loop;
import java.util.Scanner;

public class Cgpa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of subjects: ");
        int numSubjects = input.nextInt();

        int[] marks = new int[numSubjects];

        for (int i = 0; i < numSubjects; i++) {
            System.out.print("Enter the marks for subject " + (i + 1) + ": ");
            marks[i] = input.nextInt();
        }

        float cgpa = calculateCGPA(marks);

        System.out.println("The CGPA is: " + cgpa);

    }

    public static float calculateCGPA(int[] marks) {

        float total = 0;

        for (int mark : marks) {
            total += mark;
        }

       return total / marks.length;


    }
}
