package com.empmanagement.main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.employee.services.AccountManagement;
import com.empmanagement.database.credentials.DbCredentials;
import com.mysql.cj.jdbc.result.UpdatableResultSet;
import com.mysql.cj.x.protobuf.MysqlxCrud.Update;
import com.mysql.cj.x.protobuf.MysqlxResultset.FetchSuspendedOrBuilder;

public class Main {
	
	public static void main(String[] args) {
		DbCredentials oracle=new DbCredentials("scott","tiger", "jdbc:oracle:thin:@//localhost:1521/xe");
		DbCredentials mySQL=new DbCredentials("root","tiger", "jdbc:mysql://localhost:3306/school");
		DbCredentials postgresql=new DbCredentials("postgres","123", "jdbc:postgresql://localhost:5432/school");
		Scanner sc=new Scanner(System.in);
		while(true) {
		System.out.println("EMP DATA MANAGEMENT SYSTEM");
		System.out.println("1.VIEW DATA");
		System.out.println("2.INSERT DATA");
		System.out.println("3.UPDATE DATA");
		System.out.println("4.DELETE DATA");
		System.out.println("5.Exit");
		System.out.println("Enter your Choice:");
		int choice=sc.nextInt();
		switch(choice) {
		case 1:{
			AccountManagement.display(oracle);
			break;
		}
		case 2:{
			AccountManagement.insert(oracle);
			break;
		}
		case 3:{
			AccountManagement.update(oracle);
			break;
		}
		case 4:{
			AccountManagement.delete(oracle);
			break;
		}
		case 5:{
			System.exit(0);
			break;
		}
		default: System.out.println("INVALID CHOICE");
		}
		
		
	}
}
}
