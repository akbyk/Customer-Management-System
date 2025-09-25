package exception;

/**
 * Custom exception thrown when a customer's balance becomes invalid.
 * This exception is used to enforce business rules regarding customer balances.
 * 
 * @author Customer Management System
 * @version 1.0
 */
public class InvalidBalanceException extends Exception {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * Constructs a new InvalidBalanceException with the specified detail message.
     * 
     * @param message the detail message explaining why the balance is invalid
     */
    public InvalidBalanceException(String message) {
        super(message);
    }
    
    /**
     * Constructs a new InvalidBalanceException with the specified detail message and cause.
     * 
     * @param message the detail message explaining why the balance is invalid
     * @param cause the cause of this exception
     */
    public InvalidBalanceException(String message, Throwable cause) {
        super(message, cause);
    }
    
    /**
     * Creates an InvalidBalanceException for negative balance scenarios.
     * 
     * @param currentBalance the current balance that is invalid
     * @return InvalidBalanceException with a descriptive message
     */
    public static InvalidBalanceException negativeBalance(double currentBalance) {
        return new InvalidBalanceException(
            String.format("Balance cannot be negative. Current balance: $%.2f", currentBalance)
        );
    }
    
    /**
     * Creates an InvalidBalanceException for insufficient funds scenarios.
     * 
     * @param currentBalance the current balance
     * @param requestedAmount the amount that was requested
     * @return InvalidBalanceException with a descriptive message
     */
    public static InvalidBalanceException insufficientFunds(double currentBalance, double requestedAmount) {
        return new InvalidBalanceException(
            String.format("Insufficient funds. Current balance: $%.2f, Requested amount: $%.2f", 
                         currentBalance, requestedAmount)
        );
    }
}
