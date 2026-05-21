package bd.edu.seu.bank.services;

import bd.edu.seu.bank.interfases.UserInterface;
import bd.edu.seu.bank.models.User;
import bd.edu.seu.bank.utils.ConnectionSingleTone;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserService implements UserInterface {

    @Override
    public void registration(String name, String mobile, String pin) {
        try{
            Connection connection = ConnectionSingleTone.getConnection();
            String sql = "INSERT INTO USERS VALUES(?,?,?);";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,name);
            preparedStatement.setString(2, mobile);
            preparedStatement.setString(3,pin);

            preparedStatement.execute();



        }catch(SQLException e)
        {
            IO.println("Failed to conect");
            e.printStackTrace();
        }
    }

    @Override
    public User login(String mobile, String pin) {


        try{
            Connection connection = ConnectionSingleTone.getConnection();
            String sql = "SELECT * FROM USERS WHERE mobile=? AND pin =?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, mobile);
            preparedStatement.setString(2,pin);

            ResultSet resultSet = preparedStatement.executeQuery();
            if(!resultSet.next())
            {
                return null;
            }

            String name = resultSet.getString("name");
            return new User(name, mobile);



        }catch(SQLException e)
        {
            IO.println("Failed to conect");
            e.printStackTrace();
            return null;

        }

    }
}
