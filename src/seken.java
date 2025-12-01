import java.util.Scanner;

public class Score {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Score (0-100): ");

            // input validation for score
            int score;
            try {
                score = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            String grade = "";

            if (score >= 80 && score <= 100) {
                grade = "A";
            } else if (score >= 60 && score < 80) {
                grade = "B";
            } else if (score >= 40 && score < 60) {
                grade = "C";
            } else if (score >= 0 && score < 40) {
                grade = "FAIL";
            } else {
                System.out.println("Invalid score!");
                continue;
            }

            System.out.println("Name: " + name + "  Grade: " + grade);

            System.out.print("Do you want to check another student (yes/no)? ");
            String again = sc.nextLine().toLowerCase();

            if (!again.equals("yes")) {
                break;
            }
        }

        System.out.println("Thanks!");
        sc.close();
    }
}

