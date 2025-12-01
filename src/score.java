import java.util.Scanner;

public class score {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        while(true){

            System.out.print("Enter Name: ");
            String Name = sc.nextLine();
            System.out.print("Enter Score ( 0-100): ");
            int score = sc.nextInt();
            String grade = new String();

            if (score >= 80 && score <= 100) {
                grade = "A";
            } else if (score >= 60 && score < 80) {
                grade = "B";
            } else if (score >= 40 && score < 60) {
                grade = "C";
            } else if (score >= 0 && score < 40) {
                grade = "FAIL";
            } else {
                System.out.println("invalid score");
                continue;
            }
            System.out.println("Name:"+Name+"  Score:"+grade);

            System.out.println("do you want to check another student (yes/no) ?");
            String again = sc.nextLine().toLowerCase();

            if (!again.equals("yes")) {
                break;
            }

        }

        //System.out.print("\n thanks");
    }
}
