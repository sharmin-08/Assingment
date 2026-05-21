package bd.edu.seu.bank.services;

import bd.edu.seu.bank.interfases.TransactionInterface;
import bd.edu.seu.bank.models.Transaction;
import bd.edu.seu.bank.models.User;
import bd.edu.seu.bank.utils.ConnectionSingleTone;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TransactionService implements TransactionInterface {
    @Override
    public void addTransaction(String mobile, String type, double amount) {

        try{
            Connection connection = ConnectionSingleTone.getConnection();
            String sql = "INSERT INTO TRAN VALUES(?,?,?);";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,mobile);
            preparedStatement.setString(2, type);
            preparedStatement.setDouble(3,amount);

            preparedStatement.execute();



        }catch(SQLException e)
        {
            IO.println("Failed to conect");
            e.printStackTrace();
        }

    }

    @Override
    public List<Transaction> getAllTransaction(String mobile) {
       List<Transaction> transactionList = new ArrayList<>();
        try{
            Connection connection = ConnectionSingleTone.getConnection();
            String sql = "SELECT * FROM TRAN WHERE mobile=? ";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, mobile);


            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next())
            {
                String type = resultSet.getString("type");
                double amount = resultSet.getDouble("amount");
                transactionList.add(new Transaction(mobile, type, amount));
            }



        }catch(SQLException e)
        {
            IO.println("Failed to conect");
            e.printStackTrace();
            return null;

        }
        return transactionList;
    }

    @Override
    public double getBalance(String mobile) {
        List<Transaction> transactionList = getAllTransaction(mobile);
        double balance =0;
        for(Transaction transaction : transactionList)
        {
            if(transaction.getType().equals("Deposit"))
            {
                balance +=transaction.getAmount();
            }
            else
            {
                balance -=transaction.getAmount();
            }
        }
        return balance;
    }


    public void delete(String type) {
        try {
            Connection con = ConnectionSingleTone.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("DELETE FROM dress WHERE mobile = ?");
            ps.setString(1, type);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(String mobile, String type, double amount)
    {
        try{
            Connection connection = ConnectionSingleTone.getConnection();
            String sql = "UPDATE TRAN SET  type=?, amount=? WHERE mobile =?;";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,type);
            preparedStatement.setDouble(2,amount);
            preparedStatement.setString(3,mobile);
            preparedStatement.executeUpdate();
        }catch(SQLException e)
        {
            IO.println("Faield to update");
            e.printStackTrace();
        }
    }

}
