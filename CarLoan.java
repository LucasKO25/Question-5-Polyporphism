class CarLoan extends Loan {
    private String car_lien;

    // No-arg constructor
    public CarLoan() {
        loan_id = "Not Assigned";
        customer_name = "Unknown";
        amount = 0.0;
    }

    //  Assign lien
    public void setCarLien(String lien) {
        car_lien = lien;
    }

    //  Return lien
    public String getCarLien() {
        return car_lien;
    }

    // Implementation of abstract method
    public void loanType() {
        loan_type = "Car Loan";
    }
}

