abstract class Loan {
    protected String loan_id;
    protected String loan_type;
    protected double amount;
    protected String customer_name;

    // Default constructor
    public Loan() {
        amount = 0.0;
    }

    // Set methods
    public void setLoanID(String id) {
        loan_id = id;
    }

    public void setCustomerName(String name) {
        customer_name = name;
    }

    //Get methods
    public String getLoanID() {
        return loan_id;
    }

    public String getCustomerName() {
        return customer_name;
    }

    //Set amount
    public void setAmount(double amt) {
        amount = amt;
    }

    // Get amount
    public double getAmount() {
        return amount;
    }

    // Abstract method
    public abstract void loanType();
}
