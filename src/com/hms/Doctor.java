package com.hms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctor{
	
	
	private Connection conn;
	Scanner sc=new Scanner(System.in);
	
	public Doctor(Connection conn) {
		this.conn=conn;
		
	}
	
	public void addDoctor() throws SQLException {
		System.out.println("Enter Doctor Name : ");
		String name=sc.next();
		
		//System.out.println("Enter patient age : ");
		//int age=sc.nextInt();
		
		System.out.println("ENter Department Specilist : ");
		String department=sc.next();
		
		String query="insert into doctors(name,department) values(?,?)";
		
		try(PreparedStatement ps=conn.prepareStatement(query)){
			ps.setString(1, name);
			//ps.setInt(1, age);
			ps.setString(2, department);
			
			
			if(ps.executeUpdate() >0) {
				System.out.println("\n DOCTOR DETAILS ADDED Successfully..!");
				
			}
			else
				System.out.println("\n DOCTOR DETAILS FAILED to add....");	
			
		}
		
		
		
	}
	
	
	public void viewDoctor() throws SQLException {
		String query="select * from doctors";
		try(PreparedStatement ps=conn.prepareStatement(query)) {
			try(ResultSet rs=ps.executeQuery()) {
				System.out.println("\n Doctor Details : ");
				
				while(rs.next()) {
					 int id =rs.getInt("id");
					 String name=rs.getString("name");
					 //int age=rs.getInt("age");
					 String department = rs.getString("department");
					 System.out.println("\n Doctor id : "  +id);
					 System.out.println("\n Doctor name : "  +name);
					 //System.out.println("Patient age : "  +age);
					 System.out.println("\n Doctor Department Specilist : "  +department);
				}
			}
	
	}
}
	
	public boolean getDoctorById(int id) throws SQLException {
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

