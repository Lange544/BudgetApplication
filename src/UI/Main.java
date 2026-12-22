package UI;

import Data.Account;
import Data.Budget;
import Data.Invoice;
import Storage.BudgetStorage;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

import static Data.Budget.getBudget;
import static Storage.BudgetStorage.loadBudgets;
import static Storage.BudgetStorage.saveBudgets;
import static Storage.accountStorage.loadAccounts;

public class Main { 
    Scanner scanner;
    Budget budget;

    static void main(){
        Scanner scanner = new Scanner(System.in);


        displayWelcomeMessage();

        ArrayList<Account> accounts = loadAccounts();
        ArrayList<Budget> budgets = loadBudgets();
        ArrayList<Invoice> invoices = new ArrayList<>();

        if(budgets.isEmpty()){
            Account initialAccount = new Account(1, "Dawson2", 10000, budgets, invoices, LocalDate.now());
            accounts.add(initialAccount);
            Budget initialBudget = calculateNewBudget(scanner);
            budgets.add(initialBudget);
        } else
        runMenuChoice(scanner, budgets);
    }


    ///MUST DOs
    /// refactor addPurchase to remove ammount from current balance instead of tatalIncome
    /// Add ability to search accounts
    /// add ability to edit account, name and ID
    /// add ability to edit budget TotalIncome and Name
    /// Have Main load accounts, that track both accounts and those account's budgets and those budget's lineitems
    ///

//=================================================================================================================//
    //METHODS//
    
    //Display Methods
    


    public static void displayWelcomeMessage() {
        System.out.println();
        System.out.println("Welcome to the Budget Calculator App");
        displaySeperator();

    }

    public static void displaySeperator(){
    System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    }

    public static void displayMenu(){
        System.out.println("\n~~~~MAIN MENU ~~~~\n");
        System.out.println("1. View Budget");
        System.out.println("2. Input Purchase");
        System.out.println("3. Calculate New Budget");
        System.out.println("4. Display all Budgets");
        System.out.println("0. Exit Application\n");

    }

    public static String displayMenuChoices( int min, int max){
        return "Enter a choice" + "(" + min + " - " + max + "): ";
    }

    public static void displayBudget(Budget budget) {
        System.out.println(budget.toString());
    }

    public static void displayBudgetsShort(ArrayList<Budget> budgets) {
        for  (Budget budgetList : budgets) {
            System.out.println(budgetList.toShortString());
        }
    }

    public static void displayBudgets(ArrayList<Budget> budgets){
        for (Budget budgetList : budgets){
            System.out.println(budgetList.toString());
        }
    }

    public static void displayMoneyAmount(double amount){
        NumberFormat localFormat = NumberFormat.getCurrencyInstance();
        String defaultOutput = localFormat.format(amount);
        System.out.println(defaultOutput);
    }
    
    /////////////////
    //Action Methods
    /////////////////


    public static void runMenuChoice(Scanner scanner, ArrayList<Budget> budgets) {
        boolean running = true;
        do {
            displayMenu();
            String choice = getValidString(scanner, displayMenuChoices(0, 4));
            switch (choice) {
                case "1" -> {
                    System.out.println("\n~~~~View Budget~~~~\n");
                    displayBudgetsShort(budgets);
                    findBudget(budgets, scanner);
                }
                case "2" -> {
                    System.out.println("\n~~~~Input Purchase~~~~\n");
                    System.out.println("~~~~~~~~~~~~~~~~~");
                    Budget searchBudget = findBudget(budgets, scanner);
                    addPurchase(scanner, searchBudget);
                    BudgetStorage.saveBudgets(budgets);
                }
                case "3" -> {
                    System.out.println("\n~~~~Budget Calculator~~~\n");
                    Budget newBudget = calculateNewBudget(scanner);
                    budgets.add(newBudget);
                }
                case "4" -> {
                    System.out.println("\n~~~~All Budgets~~~~\n");
                    displayBudgets(budgets);

                }
                case "0" -> {
                    running = false;
                    System.out.println("Exiting Application...");
                    BudgetStorage.saveBudgets(budgets);
                }
                default -> {
                    System.out.println("Invalid choice");
                }
            }
        } while (running);
    }

    public static Budget findBudget(ArrayList<Budget> list, Scanner scanner) {
        try {
            boolean running = true;
            while (running) {
                String targetName = getValidString(scanner, "Enter name of budget: ");

                int index = -1;

                // Loop through to find a match by name
                for (int i = 0; i < list.size(); i++) {
                    if (targetName != null && list.get(i).getName().equalsIgnoreCase(targetName)) {
                        index = i;
                        break;
                    }
                }

                Budget foundBudget = getBudget(list, index);

                if (foundBudget != null) {
                    System.out.println("Success! found budget: " + foundBudget.getName() + " at position " + index);
                    System.out.println("Displaying Budget...\n");
                    displayBudget(foundBudget);
                    return foundBudget;
                } else {
                    System.out.println("Display failed: Budget '" + targetName + "' could not be located.");
                }
            }
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Index out of bounds!");
        }
        return null;
    }

    public static int findBudgetIndex(ArrayList<Budget> list, Budget target){
        int index = list.indexOf(target);

        if (index == -1) {
            System.out.println("Notice: " + target + " was not found in the list.");
        }
        return index;
    }
    

    public static Budget calculateNewBudget(Scanner scanner) {
        LocalDate startDate = LocalDate.now();
        double totalIncome = getValidDouble(scanner, "Enter Monthly Income:", 0, 1000000);
        String name = getValidString(scanner, "Enter your name");
        System.out.println();

        return new Budget(name, startDate, totalIncome);
    }


    public static double addPurchase (Scanner scanner, Budget budget){
        boolean isTrue = true;
        do{
            double purchaseAmount = getValidDouble(scanner,"Enter Purchase Amount: ",1,10000);
            boolean confirmationChoice = confirmPurchase(scanner, "Is purchase amount: " + "-" + purchaseAmount + " correct(y/n)?", purchaseAmount);
            if (confirmationChoice == false) {
                continue;
            }
            double updatedBalance = budget.getWantMoney() - purchaseAmount;
            budget.setWantMoney(updatedBalance);
            System.out.print("Updated Balance: ");
            displayMoneyAmount(updatedBalance);
            boolean choice = continueOrExitMethod(scanner, "Would you like to add another purchase (y/n): ");
            if (choice == false) {
                isTrue = false;
            }
        } while (isTrue);
        return budget.getWantMoney();
    }

    public static boolean confirmPurchase (Scanner scanner, String prompt, double purchaseAmount){
        NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.US);
        String formattedPurchaseAmount = currency.format(purchaseAmount);
        boolean running = true;
        boolean choice = true;
        do{
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.equals("y")) {
                System.out.print("Purchase Amount: " + "-" + formattedPurchaseAmount + " Confirmed!\n");
                choice = true;
                running = false;
            } else if (input.equals("n")) {
                System.out.println("Purchase Amount: " + "-" + formattedPurchaseAmount + " Cancelled!\n");
                choice = false;
                running = false;
            } else {
                System.out.println("Invalid input, please try again.");
            }
        } while (running);
        return choice;
    }

    public static boolean continueOrExitMethod (Scanner scanner, String prompt){
        boolean running = true;
        boolean choice = true;
        do {
            System.out.print(prompt);
            String choiceInput = scanner.nextLine().trim();
            if (choiceInput.equalsIgnoreCase("n")) {
                running = false;
                choice = false;
                System.out.println("Exiting Purchase Input menu...");
            } else if (choiceInput.equalsIgnoreCase("y")) {
                System.out.println("Let's do another!\n");
                choice = true;
                running = false;
            } else
                System.out.println("Invalid choice, you must enter y or n");
        } while (running);
        return choice;
    }


///////////////////////////
//// Validation Methods////
///////////////////////////

    public static int getValidInt(Scanner scanner, String prompt, int min, int max) {
        int input = -1;
        boolean isValid = false;

        do {
            System.out.print(prompt + " (" + min + "-" + max + "): ");

            //check if input is an actual integer
            if (!scanner.hasNextInt()) {
                System.out.println("Error: That is not a valid number. Try again.");
                scanner.nextLine();
                continue;
            }
            input = scanner.nextInt();
            scanner.nextLine();

            //check if integer falls within range
            if (input < min || input > max) {
                System.out.println("Error: Number must be between " + min + " and " + max + ".");
            } else {
                isValid = true; //Input is completely valid, breaks loop
            }
        } while (!isValid);
        return input;
    }

    public static String getValidString(Scanner scanner, String prompt) {
        String input = "";
        boolean isValid = false;

        while (!isValid) {
            System.out.print(prompt);
            input = scanner.nextLine().trim(); // Read the full line and remove leading/trailing spaces

            // Check if the input is empty
            if (input.isEmpty()) {
                System.out.println("Error: Input cannot be blank. Try again.");
            } else {
                isValid = true; // Input is valid text, breaks the loop
            }
        }
        return input;
    }

    public static double getValidDouble(Scanner scanner, String prompt, int min, int max) {
    boolean running = true;
    double inputValue = 0;
    String input = "";

    do {
        System.out.print(prompt);
        input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("Error: Input cannot be blank. Try again.");
        }
        else  {
            try {
                inputValue = Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input. Try again.");
            }
            if (inputValue >= min && inputValue <= max) {
                running = false;
            }
            else if (inputValue < min || inputValue > max) {
                System.out.println("Error: Purchase amount must be between " + min + " and " + max + ".");
            }
        }
    }  while (running);
    return inputValue;
    }
}