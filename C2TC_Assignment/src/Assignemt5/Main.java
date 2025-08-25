package Assignemt5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Asking user input clearly
        System.out.println("Enter your choice of Airline:");
        System.out.println("1 - AirIndia");
        System.out.println("2 - KingFisher");
        System.out.println("3 - Indigo");
        int choice = sc.nextInt();

        System.out.print("Enter hours of travel: ");
        int hours = sc.nextInt();

        System.out.print("Enter cost per hour: ");
        double costPerHour = sc.nextDouble();

        Airfare airfare = null;

        switch (choice) {
            case 1:
                airfare = new AirIndia(hours, costPerHour);
                break;
            case 2:
                airfare = new KingFisher(hours, costPerHour);
                break;
            case 3:
                airfare = new Indigo(hours, costPerHour);
                break;
            default:
                System.out.println("Invalid Choice! Please select 1, 2, or 3.");
                System.exit(0);
        }

        // Display result
        airfare.display();

        sc.close();
    }
}
