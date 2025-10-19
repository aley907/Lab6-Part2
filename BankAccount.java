/**
 * BankAccount class stores a savings account's annual interest rate
 * and balance. It also tracks total deposits, withdrawals, and interest
 * earned over the months.
 * @author Alexander Ley, aley@student.sdccd.edu
 * @version 1.0
 * @since 10/18/2025
 */
public class BankAccount {
    // Fields (private for encapsulation)
    private double balance;
    private double totalDeposit;
    private double totalWithdraw;
    private double totalInterest;
    private double monthlyIntRate; // Monthly interest rate

    // No-arg constructor
    /**
     * No-arg constructor sets all numeric fields to 0.
     */
    public BankAccount() {
        // Sets all instance variables to 0
        this.balance = 0.0;
        this.totalDeposit = 0.0;
        this.totalWithdraw = 0.0;
        this.totalInterest = 0.0;
        this.monthlyIntRate = 0.0;
    }

    // Constructor with balance and annual interest rate
    /**
     * Constructor that accepts the account's starting balance and the
     * annual interest rate (APR). It calculates and sets the monthly interest rate.
     * @param bal The starting balance of the account.
     * @param annualIntRate The annual interest rate as a percentage (e.g., 4.4 for 4.4%).
     */
    public BankAccount(double bal, double annualIntRate) {
        this.balance = bal;
        this.totalDeposit = 0.0;
        this.totalWithdraw = 0.0;
        this.totalInterest = 0.0;
        // Divide the annual rate by 100 to get a decimal, then by 12 for the monthly rate.
        setMonthlyIntRate(annualIntRate);
    }

    // Setter for the monthly interest rate
    /**
     * Calculates and sets the monthly interest rate based on the annual rate.
     * @param annualIntRate The annual interest rate as a percentage.
     */
    public void setMonthlyIntRate(double annualIntRate) {
        // Divide the annual rate by 100 to get a decimal, then by 12 for the monthly rate.
        // Formula: (annualIntRate / 100) / 12
        this.monthlyIntRate = (annualIntRate / 100.0) / 12.0;
    }

    // Method to add a deposit
    /**
     * Adds the deposit amount to the balance and updates the total deposits.
     * @param add The amount to deposit.
     */
    public void makeDeposit(double add) {
        this.balance += add;
        this.totalDeposit += add;
    }

    // Method to process a withdrawal
    /**
     * Subtracts the withdrawal amount from the balance and updates the total withdrawals.
     * @param sub The amount to withdraw.
     */
    public void makeWithdraw(double sub) {
        this.balance -= sub;
        this.totalWithdraw += sub;
    }

    // Method to calculate and add monthly interest
    /**
     * Calculates the monthly interest. The interest is only added if the
     * current balance is greater than 0. The interest is added to the balance
     * and tracked in the total interest.
     */
    public void calcInterest() {
        if (this.balance > 0) {
            // monthlyInterest = monthlyIntRate * balance
            double monthlyInterest = this.monthlyIntRate * this.balance;
            this.balance += monthlyInterest;
            this.totalInterest += monthlyInterest;
        }
    }

    // Getter methods
    
    /**
     * Gets the current balance of the account.
     * @return The current account balance.
     */
    public double getBalance() {
        return this.balance;
    }

    /**
     * Gets the total amount deposited over the months.
     * @return The total deposits.
     */
    public double getDeposit() {
        return this.totalDeposit;
    }

    /**
     * Gets the total amount withdrawn over the months.
     * @return The total withdrawals.
     */
    public double getWithdraw() {
        return this.totalWithdraw;
    }

    /**
     * Gets the total interest earned over the months.
     * @return The total interest earned.
     */
    public double getInterest() {
        return this.totalInterest;
    }
}