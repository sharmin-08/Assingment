package bd.edu.seu.bank.interfases;

import bd.edu.seu.bank.models.Transaction;

import java.util.List;

public interface TransactionInterface {
    void addTransaction(String mobile , String type, double amount);
    List<Transaction>  getAllTransaction(String mobile);
    double getBalance(String mobile);

}
