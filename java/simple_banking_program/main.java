import java.util.Scanner;
import java.util.InputMismatchException;
public class main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        // VARIABLES
        double balance = 0; 
        boolean isRunning = true;
        int choice;
        // DISPLAY MENU
        while (isRunning) {

        System.out.println("*************************");
        System.out.println("***  Banking Program  ***");
        System.out.println("*************************");
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdrwa");
        System.out.println("4. Exit");
        System.out.println("Select an option (1-4): ");
        choice = scanner.nextInt();

        switch(choice){
            case 1 -> showBalance(balance);
            case 2 -> balance += deposit();
            case 3 -> balance -= withdraw(balance);
            case 4 -> isRunning = false;
            default -> System.out.println("INVALID! Try Again...");
            }

        }
        System.out.println("Thank you, Have a nice day!");
        scanner.close();
    }
    static void showBalance(double balance){
        System.out.println("\n");
        System.out.printf("Your balance is: $%.2f\n", balance);
        System.out.println("\n");
    }
    static double deposit(){
        double amount;
        System.out.print("Enter an amount to be deposited: ");
        amount = scanner.nextDouble();

        if(amount < 0){
            System.out.println("Amount can't be negative");
        }
        else{
            return amount;
        }
        return 0;
    }
    static double withdraw(double balance){
        double amount;
        System.out.println("Enter amount to be withdrawn: ");
        amount = scanner.nextDouble();

        if(amount > balance){
            System.out.println("INSUFFICIENT FUNDS");
            return 0;
        }
        else if(amount < 0){
            System.out.println("Amount can't be negative");
            return 0;
        }
        else{
            return amount;
        }
    }
}