package com.all.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.all.model.XyzAdmins;
import com.all.util.Constants;
import com.all.util.DBConnection;

public class XyzAdminsDao {
public void saveAdmins(XyzAdmins admin){
	Connection connection = DBConnection.getConnection();
	try {
		PreparedStatement statement = connection.prepareStatement(Constants.SAVE_ADMINS);
		statement.setString(1, admin.getEmail());
		statement.setString(2, admin.getPassword());
		statement.executeUpdate();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
public boolean isValid(XyzAdmins admin) {
	Connection connection = DBConnection.getConnection();
	
	try {
		PreparedStatement statement = connection.prepareStatement(Constants.GET_ADMIN);
		statement.setString(1, admin.getEmail());
		ResultSet executeQuery = statement.executeQuery();
		String email = null;
		String password = null;
		if(executeQuery.next()) {
			 email = executeQuery.getString(1);
			 password = executeQuery.getString(2);
			 return (email.equals(admin.getEmail())) && (password.equals(admin.getPassword()));
		}else {
			return false;
		}
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return false;
}
}
