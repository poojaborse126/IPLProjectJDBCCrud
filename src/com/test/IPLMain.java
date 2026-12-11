package com.test;

import java.util.Scanner;

public class IPLMain {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n..... IPL PLAYER MANAGEMENT SYSTEM ....");
            System.out.println("1. Display All Players");
            System.out.println("2. Display Batsman");
            System.out.println("3. Display Bowler");
            System.out.println("4. Search Player By ID");
            System.out.println("5. Search Players By Team");
            System.out.println("6. Highest Score");
            System.out.println("7. Maximum Wickets");
            System.out.println("8. Top 5 Players");
            System.out.println("9. Update Score");
            System.out.println("10. Update Complete Player Details");
            System.out.println("11. Delete Player");
            System.out.println("12. Insert New Player");
            System.out.println("13. Sort By Name");
            System.out.println("14. Sort By Score");
            System.out.println("15. Search By Team And Category");
            System.out.println("0. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1: IPLOperations.displayAll(); break;
            case 2: IPLOperations.displayBatsman(); break;
            case 3: IPLOperations.displayBowler(); break;
            case 4: IPLOperations.searchById(); break;
            case 5: IPLOperations.searchByTeam(); break;
            case 6: IPLOperations.highestScore(); break;
            case 7: IPLOperations.maximumWickets(); break;
            case 8: IPLOperations.topFive(); break;
            case 9: IPLOperations.updateScore(); break;
            case 10: IPLOperations.updatePlayer(); break;
            case 11: IPLOperations.deletePlayer(); break;
            case 12: IPLOperations.insertPlayer(); break;
            case 13: IPLOperations.sortByName(); break;
            case 14: IPLOperations.sortByScore(); break;
            case 15: IPLOperations.searchTeamCategory(); break;

            case 0:
                System.out.println("Thank You!");
                break;

            default:
                System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}