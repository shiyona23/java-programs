import java.util.Scanner;

public class Travel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int distance = sc.nextInt();
        int waitingTime = sc.nextInt();

        int travelCharge;
        int waitingCharge;
        int totalFare;

        if (distance <= 3) {
            travelCharge = 50;
        } else {
            travelCharge = 50 + (distance - 3) * 12;
        }

        waitingCharge = waitingTime * 2;
        totalFare = travelCharge + waitingCharge;

        System.out.println("Travel Charge: " + travelCharge);
        System.out.println("Waiting Charge: " + waitingCharge);
        System.out.println("Total Fare: " + totalFare);

        sc.close();
    }
}