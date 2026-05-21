package bd.edu.seu.bank.models;

public class Transaction {
    private String mobile;
    private String type;
    private double amount;

    public Transaction() {
    }

    public Transaction(String mobile) {
        this.mobile = mobile;
    }

    public Transaction(String mobile, String type, double amount) {
        this.mobile = mobile;
        this.type = type;
        this.amount = amount;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getMobile() {
        return mobile;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }
}
