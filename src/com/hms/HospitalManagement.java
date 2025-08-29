package com.hms;
 
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;
 
public class HospitalManagement {
	
     public static void main(String[] args) throws ClassNotFoundException,SQLException {
    	 
    	 Scanner sc= new Scanner(System.in);
	
    	 
    	 try(Connection conn=DatabaseService.getConnection()) {
    		 
    		 Patient patient=new Patient(conn);
    		 Doctor doctor=new Doctor(conn);
    		 BookAppointment appointment =new  BookAppointment(conn,patient,doctor);
    		 
    		 while(true) {
    			 
    			 System.out.println("\n ***** HOSPITALMANAGEMENTSYSTEM *****");
    			 System.out.println("\n 1. Add Patient");
    			 System.out.println("\n 2. Add Doctor");
      			 System.out.println("\n 3. View Patient");
    			 System.out.println("\n 4. View Doctor");
    			 System.out.println("\n 5. Book Apointment");
    			 System.out.println("\n 6. Exist");
    			 
    			 System.out.println("\n Enter your choice :  ");
    			  int ch=sc.nextInt();
    			  switch(ch) {
    			  case 1:
    				   patient.addPatient();
    				  break;
    			  case 2:
    				  doctor.addDoctor();
    				  
    				  break;
    			  case 3: 
    				  patient.viewPtaient() ;
    				  break;
    			  case 4:
    				   doctor.viewDoctor();
    				  break;
    			  case 5:
    				   appointment.bookAppointment();
    				  break;
    			  case 6:
    				  //exit
    				  sc.close();
    				  return;
    			   default:
    				   System.out.println("/n PLEASE ENETR VALID Choice....");
    				   break;
    			  
    			  }
    			 
    		 }
}

		 
		 
		 //sc.close();
	}

}
