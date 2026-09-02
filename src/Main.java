import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner IN = new Scanner(System.in);

        System.out.println("====== JAVA ACTIVITY PORTFOLIO =======");
        System.out.println("NAME: PARDILLO JOSEPH");
        System.out.println("SECTION & YEAR: BSIT -2A");
        System.out.println("========== CONTENT ==========");
        System.out.println("1. Activity");
        System.out.println("2. Activity");
        System.out.println("=========================");
        System.out.print("Enter your choice: ");

        int select = IN.nextInt();

        if (select == 1) {
            Activity1 act1 = new Activity1();
            act1.greetUser();
        } else if (select == 2) {
            Activity2 act2 = new Activity2();
            act2.greetUser();
        } else {
            System.out.println("Invalid choice");
        }
    }
}