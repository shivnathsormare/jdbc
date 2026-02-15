package com.jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;



public class demo {
	public static void main(String[] args) {
		int id=244;
		String name="shivsormare";
		double salary =80000;
		
		
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/shivnath","root","root");
		Statement st= con.createStatement();
		//st.execute("Create database shivnath");
		//st.execute("use shivnath");
		//st.execute("create table employee(id int ,name varchar(50),salary float)");
		st.execute("insert into employee values (1,'shivnath',4450)");
		st.execute("insert into employee values('"+id+"','"+name+"','"+salary+"')");
		
		System.out.println("db Created");
		
		}catch(Exception a) {
			a.printStackTrace();
			
		}
		
		
		
		
		
		}
	}
