package bd.edu.seu.dressproject.util;

import bd.edu.seu.dressproject.controller.ConnectionSingleTone;
import bd.edu.seu.dressproject.controller.Dress;
import bd.edu.seu.dressproject.interfase.DressDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class DressImplement implements DressDao {
    @Override
    public void save(Dress dress) {

        try{
            Connection connection = ConnectionSingleTone.getConnection();
            String query = "INSERT INTO dress values(?,?,?,?,?,?,?,?,?,?,?);";
        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setString(1, dress.getName());
        preparedStatement.setString(2, dress.getType());
        preparedStatement.setString(3, dress.getSize());
        preparedStatement.setString(4, dress.getColor());
        preparedStatement.setDouble(5, dress.getPrice());
        preparedStatement.setString(6, dress.getDetails());
        preparedStatement.setString(7, dress.getLastPurchase());
        preparedStatement.setInt(8, dress.getQuantity());
        preparedStatement.setString(9, dress.getDisCode());
        preparedStatement.setString(10, dress.getGender());
        preparedStatement.setBoolean(11, dress.isBoosted());

        preparedStatement.execute();

    } catch(
    SQLException e) {
        e.printStackTrace();
    }

    }





}
