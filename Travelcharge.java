import java.util.Scanner;

public class Travelcharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter distance (km): ");
        int distance = sc.nextInt();

        System.out.print("Enter waiting time (min): ");
        int waitingTime = sc.nextInt();

        System.out.print("Enter luggage count: ");
        int luggage = sc.nextInt();

        System.out.print("Night time? (1=Yes, 0=No): ");
        int isNight = sc.nextInt();

        int travelCharge;
        int waitingCharge = 0;
        int luggageCharge = 0;
        int nightCharge = 0;
        int discount = 0;

        // 1. Travel Charge
        if (distance <= 3) {
            travelCharge = 50;
        } else {
            travelCharge = 50 + (distance - 3) * 12;
        }

        // 2. Waiting Charge - First 5 min free
        if (waitingTime > 5) {
            waitingCharge = (waitingTime - 5) * 2;
        }

        // 3. Luggage Charge
        if (luggage > 1) {
            luggageCharge = 15;
        }

        // 4. Night Charge
        if (isNight == 1) {
            nightCharge = 30;
        }

        // 5. Discount
        if (distance >= 10) {
            discount = 20;
        }

        int totalFare = travelCharge + waitingCharge + luggageCharge + nightCharge - discount;

        System.out.println("Travel Charge: " + travelCharge);
        System.out.println("Waiting Charge: " + waitingCharge);
        System.out.println("Luggage Charge: " + luggageCharge);
        System.out.println("Night Charge: " + nightCharge);
        System.out.println("Discount: " + discount);
        System.out.println("Total Fare: " + totalFare);

        sc.close();
    }
}