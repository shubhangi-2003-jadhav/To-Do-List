package com.todolist;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class TaskDao {
public static void main(String[] args) {
	
	try {
		
		Scanner sc=new Scanner(System.in);
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/todolist","root","root");
	
		while (true) {
			System.out.println("1. Insert Data");
			System.out.println("2. View Data");
			System.out.println("3. Delete Data");
			System.out.println("4. Update Data");
			
			System.out.println("Enter the Number :");
			
			int choice=sc.nextInt();
			switch(choice){
				
			case 1:
			
		System.out.println("Enter the Title :");
		String title=sc.nextLine();
		
		System.out.println("Enter the Status(pending /Done)");
		String status=sc.nextLine();
		
//	if(con!=null) {
//	System.out.println("Connected Sussessfully");
//	}
	
	String sql="Insert into Task(title,status) values(?,?)";	
	
	PreparedStatement ps=con.prepareStatement(sql);
	ps.setString(1,title);
	ps.setString(2,status);	
	ps.executeUpdate();
	System.out.println("Data Inserted Successfully......\n");
	break;
	
			case 2:
   //View Data
	Statement st=con.createStatement();
	ResultSet rs=st.executeQuery("Select * from Task ");
	
	while (rs.next()) {
		int id=rs.getInt("Id");
		String title1=rs.getString("title");
		String status1=rs.getString("status");
		String date_and_time=rs.getString("Date_and_Time");
		
		System.out.println(id +"  |"+title1 +"  |"+status1+"  |"+date_and_time+"   |\n");
	}
	
	break;
	
			case 3:
				//Delete Data
		System.out.println("Enter the Id :");
		int id=sc.nextInt();
	String s="delete from Task where id= ?";
	PreparedStatement p=con.prepareStatement(s);
	p.setInt(1, id);
	p.executeUpdate();
	System.out.println("Task Deleted Successfully....");
	break;
	
			case 4:
				System.out.println("Enter the id to update :");
				 id=sc.nextInt();
				 sc.nextLine();
				 
				 System.out.println("Enter new Status to update (done/pending) :");
				 status=sc.nextLine();
				 
				String upd="update Task set status=? where id=?";
				PreparedStatement pp=con.prepareStatement(upd);
				pp.setString(1, status);
				pp.setInt(2, id);
				pp.executeUpdate();
				break;
				
				
	default :
		System.out.println("Invalid choice :");
	     sc.close();
	    con.close();
	}
		
}
	
}catch(Exception e) {
	e.printStackTrace();
}
}
}

