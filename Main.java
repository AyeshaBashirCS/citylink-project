
package citylink;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("   CITYLINK NETWORK PLANNER");
            System.out.println("================================");

            System.out.println("1. Location Directory (Hashing)");
            System.out.println("2. City Map (Graph)");
            System.out.println("3. Network Check (BFS & DFS)");
            System.out.println("4. Fibre Network Planner");
            System.out.println("5. Emergency Dispatch (Dijkstra)");
            System.out.println("6. Fire Station Planner");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");

            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Location Directory Selected");
                    break;

                case 2:
                    System.out.println("City Map Selected");
                    break;

                case 3:
                    System.out.println("Network Check Selected");
                    break;

                case 4:
                    System.out.println("Fibre Network Planner Selected");
                    break;

                case 5:
                    System.out.println("Emergency Dispatch Selected");
                    break;

                case 6:
                    System.out.println("Fire Station Planner Selected");
                    break;

                case 0:
                    System.out.println("Thank you for using CityLink!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        input.close();
    }
}
