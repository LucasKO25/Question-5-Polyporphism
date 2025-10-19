public class LoanApp {
    public static void main(String[] args) {
        // Create car loan objects
        CarLoan loan1 = new CarLoan();
        CarLoan loan2 = new CarLoan();
        CarLoan loan3 = new CarLoan();

        // Assign values
        loan1.setLoanID("LN01");
        loan1.setCustomerName("Lucas Ofwonya");
        loan1.setAmount(6500000);
        loan1.loanType();
        loan1.setCarLien("Toyota Land Cruiser 2018");

        loan2.setLoanID("LN02");
        loan2.setCustomerName("Kanene Paul");
        loan2.setAmount(8500000);
        loan2.loanType();
        loan2.setCarLien("Toyota V8 2019");
        
        loan3.setLoanID("LN03");
        loan3.setCustomerName("Kizito Ryan");
        loan3.setAmount(55500000);
        loan3.loanType();
        loan3.setCarLien("Mercedez Benz ML350");

        // Display values
        System.out.println(" Car Loan Details ");
        displayLoan(loan1);
        displayLoan(loan2);
        displayLoan(loan3);

    }

    static void displayLoan(CarLoan c) {
        System.out.println("Loan ID: " + c.getLoanID());
        System.out.println("Customer: " + c.getCustomerName());
        System.out.println("Loan Type: Car Loan");
        System.out.println("Amount: " + c.getAmount());
        System.out.println("Car Lien: " + c.getCarLien());
        System.out.println("***********************************");
    }
}
