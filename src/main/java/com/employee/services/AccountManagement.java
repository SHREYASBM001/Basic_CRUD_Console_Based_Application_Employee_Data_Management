package com.employee.services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.employee.details.Details;
import com.empmanagement.database.credentials.DbCredentials;

public class AccountManagement {
	public static void display(DbCredentials db) {
		String selectQuery="SELECT * FROM EMP";
		
		try {
			Connection connection = DriverManager.getConnection(db.getUrl(),db.getUsername(),db.getPassword());
			PreparedStatement pstm=connection.prepareStatement(selectQuery);
			ResultSet rs=pstm.executeQuery();
			while(rs.next()) {
				System.out.println("EMPNO:"+rs.getString("EMPNO")+",ENAME:"+rs.getString("ENAME")+",JOB:"+rs.getString("JOB")+",HIREDATE:"+rs.getString("HIREDATE"));
			}
			connection.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	public static void insert(DbCredentials db) {
		String insertQuery="INSERT INTO EMP VALUES (?,?,?,?,?,?,?,?)";
		Details d1=Details.fetchDetails();
		try {
			Connection connection = DriverManager.getConnection(db.getUrl(),db.getUsername(),db.getPassword());
			PreparedStatement pstm=connection.prepareStatement(insertQuery);
			pstm.setString(1,d1.getEMPNO());
			pstm.setString(2,d1.getENAME());
			pstm.setString(3,d1.getJOB());
			pstm.setString(4,d1.getMGR());
			pstm.setString(5,d1.getHIREDATE());
			pstm.setInt(6,d1.getSAL());
			pstm.setInt(7,d1.getCOMM());
			pstm.setInt(8,d1.getDEPTNO());
			
			Integer rowsffected=pstm.executeUpdate();
			System.out.println(rowsffected+" affected");
			connection.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	public static void delete(DbCredentials db) {
		String deleteQuery="DELETE FROM EMP WHERE EMPNO=?";
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER THE EMPLOYEE ID");
		String empno=sc.next();
		try {
			Connection connection = DriverManager.getConnection(db.getUrl(),db.getUsername(),db.getPassword());
			PreparedStatement pstm=connection.prepareStatement(deleteQuery);
			pstm.setString(1,empno);
			Integer rowsffected=pstm.executeUpdate();
			System.out.println(rowsffected+" affected");
			connection.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	public static void update(DbCredentials db) {
		String updateQuery="UPDATE EMP SET EMPNO=?,ENAME=?,JOB=?,MGR=?,HIREDATE=?,SAL=?,COMM=?,DEPTNO=? WHERE EMPNO=?";
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER THE EMPLOYEE NUMBER OF ACCOUNT YOU WANT TO UPDATE");
		String empno=sc.next();
		Details d1=Details.fetchDetails();
		

		try {
			Connection connection = DriverManager.getConnection(db.getUrl(),db.getUsername(),db.getPassword());
			PreparedStatement pstm=connection.prepareStatement(updateQuery);
			pstm.setString(1,d1.getEMPNO());
			pstm.setString(2,d1.getENAME());
			pstm.setString(3,d1.getJOB());
			pstm.setString(4,d1.getMGR());
			pstm.setString(5,d1.getHIREDATE());
			pstm.setInt(6,d1.getSAL());
			pstm.setInt(7,d1.getCOMM());
			pstm.setInt(8,d1.getDEPTNO());
			pstm.setString(9,empno);
			
			Integer rowsffected=pstm.executeUpdate();
			System.out.println(rowsffected+" affected");
			connection.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
