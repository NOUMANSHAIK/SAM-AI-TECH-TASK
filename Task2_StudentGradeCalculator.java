import java.util.ArrayList;
import java.util.Scanner;

    public class Task2_StudentGradeCalculator
    {
        public static void main(String[] args)
        {
            Scanner sc = new Scanner(System.in);
            ArrayList<Double> marks = new ArrayList<>();

            System.out.print("Enter number of subjects: ");
            int n = sc.nextInt();

            for (int i = 1; i <= n; i++)
            {
                System.out.print("Enter marks for subject " + i + " (out of 100): ");
                double m = sc.nextDouble();
                marks.add(m);
            }

            double total = 0;
            for (double m : marks)
            {
                total += m;
            }
            double average = total / n;

            String grade;
            if (average >= 90)
            {
                grade = "A";
            } else if (average >= 75)
            {
                grade = "B";
            } else if (average >= 40)
            {
                grade = "C";
            } else {
                grade = "Fail";
            }

            System.out.println("\n=== Result ===");
            System.out.println("Total Marks: " + total);
            System.out.printf("Average: %.2f%%\n", average);
            System.out.println("Grade: " + grade);

            sc.close();
        }
    }

