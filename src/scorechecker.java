import java.util.Scanner;

public class scorechecker {
    public static void main(String[] args) {

        //this is comment
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Hello " + name);


        while (true) {
            System.out.println("\n=== SIMPLE MENU ===");
            System.out.println("1. Scorecheker");
            System.out.println("2. Check Mark");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.println("Hello! Welcome to Java training.");
                }

                case 2 -> {
                    System.out.print("Enter  mark: ");
                    int a = Integer.parseInt(sc.nextLine());
                    //System.out.print("Enter second mark: ");
                    //int b = Integer.parseInt(sc.nextLine());
                    System.out.println("Total = " + a);

                    int marks = a;

                    if (marks >= 80) {
                        System.out.println("A");
                    } else if (marks >= 60) {
                        System.out.println("B");
                    } else if (marks >= 40) {
                        System.out.println("C");
                    }
                    else  {
                        System.out.println("FAIL");
                    }
                }

                case 3 -> {
                    System.out.println("Goodbye!");
                    return;
                }

                default -> System.out.println("Please choose 1, 2, or 3.");
            }
        }

    }
}
