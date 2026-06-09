import java.util.Scanner;

public class Atm_Stimulator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int correctPin = 1234;
        int pin;

        double balance = 10000;
        double amount;

        String lastTransaction = "No Transaction";

        int choice;

        System.out.println("========== WELCOME TO ATM ==========");

        System.out.print("Enter ATM PIN: ");
        pin = sc.nextInt();

        if(pin != correctPin) {
            System.out.println("Incorrect PIN!");
            System.out.println("Transaction Cancelled.");
            return;
        }

        System.out.println("Login Successful!");

        do {

            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.println("Current Balance : ₹" + balance);
                    break;

                case 2:

                    System.out.print("Enter Deposit Amount : ₹");
                    amount = sc.nextDouble();

                    if(amount > 0) {

                        balance = balance + amount;

                        lastTransaction = "Deposited ₹" + amount;

                        System.out.println("Deposit Successful!");
                        System.out.println("Updated Balance : ₹" + balance);
                    }
                    else {

                        System.out.println("Invalid Amount!");

                    }

                    break;

                case 3:

                    System.out.print("Enter Withdraw Amount : ₹");
                    amount = sc.nextDouble();

                    if(amount <= balance && amount > 0) {

                        balance = balance - amount;

                        lastTransaction = "Withdrawn ₹" + amount;

                        System.out.println("Please Collect Your Cash.");
                        System.out.println("Remaining Balance : ₹" + balance);

                    }
                    else {

                        System.out.println("Insufficient Balance!");

                    }

                    break;

                case 4:

                    System.out.println("===== MINI STATEMENT =====");
                    System.out.println("Current Balance : ₹" + balance);
                    System.out.println("Last Transaction : " + lastTransaction);

                    break;

                case 5:

                    System.out.print("Are you sure you want to Exit? (Y/N): ");

                    char exit = sc.next().charAt(0);

                    if(exit == 'Y' || exit == 'y') {

                        System.out.println("Thank You For Using Our ATM.");
                        System.exit(0);

                    }

                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while(true);

    }

}