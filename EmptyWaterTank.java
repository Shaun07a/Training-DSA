import java.util.Scanner;

public class EmptyWaterTank {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int C = sc.nextInt(); // Tank capacity
        int l = sc.nextInt(); // Water added daily

        int water = C;
        int day = 1;

        while (true) {

            // Fill the tank
            water += l;
            if (water > C)
                water = C;

            // Water consumed
            water -= day;

            // Check if tank becomes empty
            if (water <= 0) {
                System.out.println(day);
                break;
            }

            day++;
        }
    }
}