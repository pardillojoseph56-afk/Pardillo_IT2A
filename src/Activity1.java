import java.util.Scanner;

public class Activity1 {
    public void greetUser() {
        Scanner IN = new Scanner(System.in);

        System.out.println("=============================");
        System.out.print("Enter Name: ");
        String name = IN.nextLine();

        System.out.print("Enter Birth Year: ");
        int Byear = IN.nextInt();

        System.out.print("Enter Gender: ");
        String gender = IN.next();

        System.out.println("=============================");
        System.out.println("Hello, " + name + "! Welcome to Java Programming");
        System.out.println("You were born in " + Byear + " and your gender is " + gender);
        System.out.println("=============================");
    }
}