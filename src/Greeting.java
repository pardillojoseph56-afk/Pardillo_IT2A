import java.util.Scanner;

public class  Greeting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Emter your name: ");
        String firstName = input.nextLine();

        System.out.print("Enter Birth Year: ");
        int birthYear = input.nextInt();
        input.nextLine();

        System.out.print("Enter your gender: ");
        String Gender = input.nextLine();


        System.out.println();
        System.out.println("Name" + firstName);
        System.out.println("Age: " + birthYear);
        System.out.println("Gender:" +Gender);
        System.out.println("Hello " +firstName +  " Welcome to Java Programming!");
        System.out.println("You were born in " +birthYear + " and your gender is " +Gender + ".");


        input.close();
    }
}