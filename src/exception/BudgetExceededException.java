package exception;

public class BudgetExceededException extends UniversitySystemException {
    public BudgetExceededException(double requested, double max) {
        super("Budget Rs." + requested + " exceeds maximum allowed Rs." + max);
    }
}
