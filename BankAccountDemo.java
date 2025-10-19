import java.util.Scanner;

/**
 * BankAccountDemo is the driver class to test the BankAccount class.
 * It provides two modes for input: whole dollars or currency (including cents).
 * @author Alexander Ley, aley@student.sdccd.edu
 * @version 1.0
 * @since 10/18/2025
 */
public class BankAccountDemo {
    public static void main (String[] args){
        Scanner keyboard = new Scanner(System.in);
        int choice = 0;
        
        // Loop to force a valid 1 or 2 input
        do {
            System.out.println("Select a mode for entering amounts:");
            System.out.println("1. Whole Dollar Mode (Enter only whole numbers)");
            System.out.println("2. Currency Mode (Enter numbers with cents, e.g., 100.50)");
            System.out.print("Enter your choice (1 or 2): ");
            
            // Check if the input is an integer
            if (keyboard.hasNextInt()) {
                choice = keyboard.nextInt();
                if (choice != 1 && choice != 2) {
                    System.out.println("\nInvalid input. Please enter 1 or 2.\n");
                }
            } else {
                System.out.println("\nInvalid input. Please enter a number.\n");
                keyboard.next(); // Consume the invalid input to avoid an infinite loop
            }
        } while (choice != 1 && choice != 2);
        
        System.out.println("===============================");
        
        // Call the appropriate method based on user choice
        if (choice == 1) {
            useWholeDollarMode();
        } else { // choice must be 2
            useCurrencyMode();
        }
        
        keyboard.close();
    }

    //used for menu option 1
    /**
     * useWholeDollarMode asks the user for the starting balance, the interest, and the number of months to
     * process. A BankAccount object is created with balance and interest rates as args.
     * A loop runs based on number of months to process. For each month deposits, withdraws,
     * and interest rate is calculated. After the loop processes, ending balance, total deposits,
     * total withdraws, and total interest is displayed. 
     */
    public static void useWholeDollarMode(){
        Scanner keyboard = new Scanner(System.in);
        // Uses int for balance and deposits/withdrawals as required for Whole Dollar Mode
        System.out.print("What is your starting balance: $");
        int balance = keyboard.nextInt();
        System.out.print("What is your interest rate? (ie enter 3.5 for 3.5%): ");
        double intRate = keyboard.nextDouble();
        System.out.print("How many months do you want to calculate? ");
        int counter = keyboard.nextInt();
        System.out.println("===============================");    //formatting
        
        // Note: The BankAccount constructor takes a double for balance, so 'balance' (an int) is automatically cast.
        BankAccount bankAccount = new BankAccount(balance, intRate);  //creates new BankAccount object
        
        for(int i=1;i<=counter;i++){
            System.out.print("Enter Month " + i + " deposits $");
            // nextInt() result (an int) is automatically cast to double for makeDeposit
            bankAccount.makeDeposit(keyboard.nextInt()); 
            System.out.print("Enter Month " + i + " withdraws $");
            // nextInt() result (an int) is automatically cast to double for makeWithdraw
            bankAccount.makeWithdraw(keyboard.nextInt());
            bankAccount.calcInterest();
        }
        
        // Display results formatted as currency
        System.out.println("\n--- Final Account Summary ---");
        System.out.printf("Ending balance: $%,.2f",bankAccount.getBalance());  
        System.out.printf("\nTotal deposits: $%,.2f",bankAccount.getDeposit());
        System.out.printf("\nTotal withdraw: $%,.2f",bankAccount.getWithdraw());
        System.out.printf("\nTotal interest: $%,.2f\n",bankAccount.getInterest());
    } //end useWholeDollarMode()

    //used for menu option 2
    /**
     * useCurrencyMode asks the user for the starting balance, the interest, and the number of months to
     * process. A BankAccount object is created with balance and interest rates as args.
     * A loop runs based on number of months to process. For each month deposits, withdraws,
     * and interest rate is calculated. After the loop processes, ending balance, total deposits,
     * total withdraws, and total interest is displayed. 
     */
    public static void useCurrencyMode(){
        Scanner keyboard = new Scanner(System.in);
        // Uses double for balance and deposits/withdrawals to allow cents
        System.out.print("What is your starting balance: $");
        double balance = keyboard.nextDouble();
        System.out.print("What is your interest rate? (ie enter 3.5 for 3.5%): ");
        double intRate = keyboard.nextDouble();
        System.out.print("How many months do you want to calculate? ");
        int counter = keyboard.nextInt();
        System.out.println("===============================");    //formatting
        
        BankAccount bankAccount = new BankAccount(balance, intRate);  //creates new BankAccount object
        
        for(int i=1;i<=counter;i++){
            System.out.print("Enter Month " + i + " deposits $");
            bankAccount.makeDeposit(keyboard.nextDouble()); // uses nextDouble()
            System.out.print("Enter Month " + i + " withdraws $");
            bankAccount.makeWithdraw(keyboard.nextDouble()); // uses nextDouble()
            bankAccount.calcInterest();
        }
        
        // Display results formatted as currency
        System.out.println("\n--- Final Account Summary ---");
        System.out.printf("Ending balance: $%,.2f",bankAccount.getBalance());  
        System.out.printf("\nTotal deposits: $%,.2f",bankAccount.getDeposit());
        System.out.printf("\nTotal withdraw: $%,.2f",bankAccount.getWithdraw());
        System.out.printf("\nTotal interest: $%,.2f\n",bankAccount.getInterest());
    }//end useCurrencyMode()

}//end class