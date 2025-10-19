import java.util.Scanner;

public class BukotoGradingSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // (c) Grading for a single student
        System.out.println("--- Single Student Grading ---");
        System.out.print("Enter student's score (0-100): ");
        int score = scanner.nextInt();

        int grade;
        String remark;

        // Determine grade and remark using if-else-if
        if (score >= 80 && score <= 100) {
            grade = 1;
            remark = "Distinction";
        } else if (score >= 75 && score <= 79) {
            grade = 2;
            remark = "Distinction";
        } else if (score >= 66 && score <= 74) {
            grade = 3;
            remark = "Credit";
        } else if (score >= 60 && score <= 65) {
            grade = 4;
            remark = "Credit";
        } else if (score >= 50 && score <= 59) {
            grade = 5;
            remark = "Credit";
        } else if (score >= 45 && score <= 49) {
            grade = 6;
            remark = "Credit";
        } else if (score >= 35 && score <= 44) {
            grade = 7;
            remark = "Pass";
        } else if (score >= 30 && score <= 34) {
            grade = 8;
            remark = "Pass";
        } else if (score >= 0 && score <= 29) {
            grade = 9;
            remark = "Fail";
        } else {
            grade = -1; // Invalid
            remark = "Invalid Score";
        }

        if (grade != -1) {
            System.out.printf("Score: %d | Grade: %d | Remark: %s%n", score, grade, remark);
        } else {
            System.out.println(remark);
        }

        // (d) Modify for 5 students and display summary
        System.out.println("\n--- Grading for 5 Students ---");
        int[] gradeCount = new int[10]; // Indexes 1-9 will be used for grades 1-9.
        int studentNumber = 1;

        while (studentNumber <= 5) {
            System.out.print("Enter score for student " + studentNumber + ": ");
            score = scanner.nextInt();

            // Re-use the grading logic from part (c)
            if (score >= 80 && score <= 100) grade = 1;
            else if (score >= 75 && score <= 79) grade = 2;
            else if (score >= 66 && score <= 74) grade = 3;
            else if (score >= 60 && score <= 65) grade = 4;
            else if (score >= 50 && score <= 59) grade = 5;
            else if (score >= 45 && score <= 49) grade = 6;
            else if (score >= 35 && score <= 44) grade = 7;
            else if (score >= 30 && score <= 34) grade = 8;
            else if (score >= 0 && score <= 29) grade = 9;
            else grade = -1;

            if (grade != -1) {
                gradeCount[grade]++; // Increment the count for the calculated grade
                studentNumber++; // Only move to next student if input was valid
            } else {
                System.out.println("Invalid score. Please enter a value between 0 and 100.");
            }
        }

        // Display summary
        System.out.println("\n--- Grading Summary ---");
        for (int g = 1; g <= 9; g++) {
            System.out.println("Grade " + g + ": " + gradeCount[g] + " student(s)");
        }
        scanner.close();
    }
}