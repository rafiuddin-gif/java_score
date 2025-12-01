import java.util.Scanner;


public class inventory {
    public static void main(String[] args) {
        System.out.println("Hello World");
        //this is comment
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Hello " + name);

    }
}
