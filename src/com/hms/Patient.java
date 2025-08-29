package com.hms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {
	
	
	private Connection conn;
	Scanner sc=new Scanner(System.in);
	
	public Patient(Connection conn) {
		this.conn=conn;
		
	}
	
	public void addPatient() throws SQLException {
		System.out.println("Enter patient Name : ");
		String name=sc.next();
		
		System.out.println("Enter patient Age : ");
		int age=sc.nextInt();
		
		System.out.println("Enter patient Gender : ");
		String gender=sc.next();
		
		String query="insert into patients(name,age,gender) values(?,?,?)";
		
		try(PreparedStatement ps=conn.prepareStatement(query)){
			ps.setString(1, name);
			ps.setInt(2, age);
			ps.setString(3, gender);
			
			
			if(ps.executeUpdate() >0) {
				System.out.println("\n PATIENT DETAILS ADDED Successfully..!");
				
			}
			else
				System.out.println("\n PATIENT DETAILS FAILED to ADD..");	
			
		}
		
		
		
	}
	
	
	public void viewPtaient() throws SQLException {
		String query="select * from patients";
		try(PreparedStatement ps=conn.prepareStatement(query)) {
			try(ResultSet rs=ps.executeQuery()) {
				System.out.println("\n Patient details : ");
				
				while(rs.next()) {
					 int id =rs.getInt("id");
					 String name=rs.getString("name");
					 int age=rs.getInt("age");
					 String gender = rs.getString("gender");
					 System.out.println("\n Patient id : "  +id);
					 System.out.println("\n Patient name : "  +name);
					 System.out.println("\n Patient age : "  +age);
					 System.out.println("\n Patient gender : "  +gender);
				}
			}
	
	}
}
	
	public boolean getPatientById(int id) throws SQLException {
		String query= "select count(1) from patients where id= ?";
		try(PreparedStatement ps=conn.prepareStatement(query)) {
			ps.setInt(1, id);
			
			try(ResultSet rs=ps.executeQuery()) {
				if( rs.next()) {
					// if count == 0 → doctor is available
					return rs.getInt(1) > 0;
				}
			}
		}
		return false;
	
	}

}
