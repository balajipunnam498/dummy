package com.all.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.all.model.Complaint;
import com.all.util.Constants;
import com.all.util.DBConnection;

public class ComplaintsDao {
public void saveComplaint(Complaint com) {
	Connection connection = DBConnection.getConnection();
	try {
		PreparedStatement statement = connection.prepareStatement(Constants.SAVE_COMPLAINT);
		statement.setString(1, com.getEmail());
		statement.setString(2, com.getComplient());
		statement.setString(3, com.getHouseNo());
		statement.setString(4, com.getDate());
		statement.setString(5, com.getPhoneNumber());
		statement.setString(6, com.getStatus());
		statement.executeUpdate();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
public List<Complaint> getUserComplaint(String email){
	Connection connection = DBConnection.getConnection();
	List<Complaint> listOfComplaints = new ArrayList<Complaint>();
	try {
		PreparedStatement statement = connection.prepareStatement(Constants.GET_USER_COMPLAINTS);
		statement.setString(1, email);
		ResultSet executeQuery = statement.executeQuery();
		while(executeQuery.next()) {
			int comId=executeQuery.getInt(1);
			String userEmail=executeQuery.getString(2);
			String complaint = executeQuery.getString(3);
			String houseNo=executeQuery.getString(4);
			String date = executeQuery.getString(5);
			String phoneNum = executeQuery.getString(6);
			String status = executeQuery.getString(7);
			Complaint complaintObj = new Complaint(comId, userEmail, complaint, houseNo, date, phoneNum, status);
			listOfComplaints.add(complaintObj);
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return listOfComplaints;
}
public List<Complaint> getComplaintHistory(String email){
	Connection connection = DBConnection.getConnection();
	List<Complaint> listOfComplaintsHistory = new ArrayList<Complaint>();
	try {
		PreparedStatement statement = connection.prepareStatement(Constants.GET_USER_COMPLAINT_HISTORY);
		statement.setString(1, email);
		ResultSet executeQuery = statement.executeQuery();
		while(executeQuery.next()) {
			int comId=executeQuery.getInt(1);
			String userEmail=executeQuery.getString(2);
			String complaint = executeQuery.getString(3);
			String houseNo=executeQuery.getString(4);
			String date = executeQuery.getString(5);
			String phoneNum = executeQuery.getString(6);
			String status = executeQuery.getString(7);
			Complaint complaintObj = new Complaint(comId, userEmail, complaint, houseNo, date, phoneNum, status);
			listOfComplaintsHistory.add(complaintObj);
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return listOfComplaintsHistory;
}
public void deleteComplaint(int comId) {
	Connection connection = DBConnection.getConnection();
	try {
		PreparedStatement statement = connection.prepareStatement(Constants.DELETE_COMPLAINT);
		statement.setInt(1, comId);
		statement.executeUpdate();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
public Complaint getComplaint(int id) {
	Connection connection = DBConnection.getConnection();
	Complaint complaint=null;
	try {
		PreparedStatement statement = connection.prepareStatement(Constants.GET_COMPLAINT);
		statement.setInt(1, id);
		ResultSet executeQuery = statement.executeQuery();
		if(executeQuery.next()) {
			int cmpId=executeQuery.getInt(1);
			String email=executeQuery.getString(2);
			String comp = executeQuery.getString(3);
			String houseNo = executeQuery.getString(4);
			String date = executeQuery.getString(5);
			String phoneNum = executeQuery.getString(6);
			String status = executeQuery.getString(7);
			complaint = new Complaint(cmpId, email, comp, houseNo, date, phoneNum, status);
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return complaint;
}
public void updateComplaint(Complaint com) {
	Connection connection = DBConnection.getConnection();
	try {
		PreparedStatement statement = connection.prepareStatement(Constants.UPDATE_COMPLAINT);
		statement.setString(1, com.getEmail());
		statement.setString(2, com.getComplient());
		statement.setString(3, com.getHouseNo());
		statement.setString(4, com.getDate());
		statement.setString(5, com.getPhoneNumber());
		statement.setString(6, com.getStatus());
		statement.setInt(7, com.getComId());
		statement.executeUpdate();

	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
public List<Complaint> getAllComplaints(){
	List<Complaint> complaints = new ArrayList<Complaint>();
	Connection connection = DBConnection.getConnection();
	try {
		PreparedStatement statement = connection.prepareStatement(Constants.GET_ALL_COMPLAINTS);
		ResultSet executeQuery = statement.executeQuery();
		while(executeQuery.next()) {
			int comId=executeQuery.getInt(1);
			String email = executeQuery.getString(2);
			String complaint=executeQuery.getString(3);
			String houseNo=executeQuery.getString(4);
			String date = executeQuery.getString(5);
			String phoneNum= executeQuery.getString(6);
			String status = executeQuery.getString(7);
			Complaint complaintobj= new Complaint(comId, email, complaint, houseNo, date, phoneNum, status);
			complaints.add(complaintobj);
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return complaints;
}

}
