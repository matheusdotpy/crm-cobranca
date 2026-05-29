package entities;

public class Debt {
    private int id;
    private double amount;
    private String dueDate;
    private String status;
    private double interestRate;

    public Debt() {

    }

    public Debt(double amount, String dueDate, int id, double interestRate, String status) {
        this.amount = amount;
        this.dueDate = dueDate;
        this.id = id;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getId() {
        return id;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public double TotalWithInterest() {
        return getAmount() + (getAmount() * interestRate);
    }

    public void PrintData() {
        System.out.printf("Client id: %d | Principal Amount: %.2f | Due Date %s | Status: %s | Interest Rate %.2f", getId(), getAmount(), getDueDate(), getStatus(), getInterestRate());
    }

    public String toString() {
        return "Client ID: " + getId() +
                " | Principal Amount: " + getAmount() +
                " | Total With Interest: " + TotalWithInterest() +
                " | Due Date: " + getDueDate() +
                " | STATUS: " + getStatus() +
                " | Interest Rate: " + getInterestRate();
    }

}
