package com.joysistvi.s06.activity;

import java.util.Scanner;

public class LoadRegistrationSimulator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String ussdCode;

        // 1. Dial USSD Code
        System.out.println("Dial *143# to access Globe Services");

        do {
            System.out.print("Enter USSD Code: ");
            ussdCode = input.nextLine();

            if (!ussdCode.equals("*143#")) {
                System.out.println("Invalid USSD Code. Please try again.\n");
            }

        } while (!ussdCode.equals("*143#"));

        // 2. Main Menu
        System.out.println("\n        * Load Registration *");
        System.out.println("    [1] Go+");
        System.out.println("    [2] Go");
        System.out.println("    [3] GoEXTRA");
        System.out.println("    [4] UNLI 5G");
        System.out.println("    [5] ALLNET");
        System.out.print("Enter a choice: ");

        int mainChoice = input.nextInt();

        String[] promos = new String[3];
        String promoCategory = "";

        // 3. Promo Sub-menus
        switch (mainChoice) {

            case 1:
                promoCategory = "Go+";
                promos = new String[]{"Go+99", "Go+129", "Go+149"};

                System.out.println("\n        *** Go+ Promos ***");
                break;

            case 2:
                promoCategory = "Go";
                promos = new String[]{"Go50", "Go90", "Go120"};

                System.out.println("\n        *** Go Promos ***");
                break;

            case 3:
                promoCategory = "GoEXTRA";
                promos = new String[]{"GoEXTRA99", "GoEXTRA129", "GoEXTRA149"};

                System.out.println("\n        *** GoEXTRA Promos ***");
                break;

            case 4:
                promoCategory = "UNLI 5G";
                promos = new String[]{"UNLI 5G 99", "UNLI 5G 149", "UNLI 5G 199"};

                System.out.println("\n        *** UNLI 5G Promos ***");
                break;

            case 5:
                promoCategory = "ALLNET";
                promos = new String[]{"ALLNET99", "ALLNET149", "ALLNET199"};

                System.out.println("\n        *** ALLNET Promos ***");
                break;

            default:
                System.out.println("Invalid choice. Program terminated.");
                input.close();
                return;
        }

        // Display selected category's promos
        for (int i = 0; i < promos.length; i++) {
            System.out.println("    [" + (i + 1) + "] " + promos[i]);
        }

        System.out.print("Enter a choice: ");
        int promoChoice = input.nextInt();

        if (promoChoice < 1 || promoChoice > 3) {
            System.out.println("Invalid promo choice. Program terminated.");
            input.close();
            return;
        }

        // 4. Promo Details Menu
        String selectedPromo = promos[promoChoice - 1];

        System.out.println("\n        *** " + selectedPromo + " Promo ***");

        // Promo descriptions
        switch (mainChoice) {
            case 1:
                System.out.println("-> Get 8 GB for all sites + 8GB");
                break;

            case 2:
                System.out.println("-> Get data for your everyday browsing");
                break;

            case 3:
                System.out.println("-> Get extra data for your everyday needs");
                break;

            case 4:
                System.out.println("-> Enjoy UNLI 5G data");
                break;

            case 5:
                System.out.println("-> Enjoy ALLNET data and calls");
                break;
        }

        System.out.println("    [1] Subscribe");
        System.out.println("    [2] Exit");
        System.out.print("Enter a choice: ");

        int actionChoice = input.nextInt();

        // 5. Subscribe or Exit
        if (actionChoice == 1) {
            System.out.println("\nYou are now subscribed to " + selectedPromo);
        } else if (actionChoice == 2) {
            System.out.println("Thank you for using Globe Services!");
        } else {
            System.out.println("Invalid choice.");
        }

        input.close();
    }
}