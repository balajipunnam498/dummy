package com.all.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.all.model.XyzUsers;
import com.all.util.Constants;
import com.all.util.DBConnection;

public class XyzUsersDao {
public void saveUsers(XyzUsers user) {
	Connection connection = DBConnection.getConnection();
	try {
		PreparedStatement statement = connection.prepareStatement(Constants.SAVE_USERS);
		statement.setString(1, user.getEmail());
		statement.setString(2, user.getPassword());
		statement.executeUpdate();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
public boolean isValidateUser(XyzUsers user) {
	Connection connection = DBConnection.getConnection();

    try {
        PreparedStatement statement = connection.prepareStatement(Constants.GET_USER);
        statement.setString(1, user.getEmail());

        ResultSet executeQuery = statement.executeQuery();

        if (executeQuery.next()) {
            String email = executeQuery.getString(1);
            String password = executeQuery.getString(2);

            return email.equals(user.getEmail()) && password.equals(user.getPassword());
        } else {
            // No user found with this email
            return false;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}
}
