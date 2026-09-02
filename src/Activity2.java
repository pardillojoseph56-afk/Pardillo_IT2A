import java.util.Scanner;

public class Activity2 {
    public void greetUser() {
        Scanner IN = new Scanner(System.in);

        System.out.println("=== CINEMA TICKET SYSTEM ===");
        System.out.print("Select Format (1: REGULAR, 2: 3D, 3: IMAX): ");
        int formatChoice = IN.nextInt();

        System.out.print("Enter Screening Hour ");
        int hour = IN.nextInt();

        String formatName;
        double basePrice;

        if (formatChoice == 1) {
            formatName = "REGULAR";
            basePrice = 350.00;
        } else if (formatChoice == 2) {
            formatName = "3D";
            basePrice = 400.00;
        } else if (formatChoice == 3) {
            formatName = "IMAX";
            basePrice = 450.00;
        } else {
            System.out.println("Invalid format choice.");
            return;
        }

        double peakFee = 0.00;
        if (hour >= 17 && hour <= 20) {
            peakFee = 50.00;
        }

        double totalCost = basePrice + peakFee;

        System.out.println();
        System.out.println("--- TICKET BREAKDOWN ---");
        System.out.println("Screening Format: " + formatName);
        System.out.printf("Base Ticket Price: PHP %.2f%n", basePrice);
        System.out.printf("Peak Hour Fee:     PHP %.2f%n", peakFee);
        System.out.println("--------------------------------------------");
        System.out.printf("TOTAL TICKET COST: PHP %.2f%n", totalCost);
        System.out.println("STATUS:            SEAT RESERVED");
    }
}