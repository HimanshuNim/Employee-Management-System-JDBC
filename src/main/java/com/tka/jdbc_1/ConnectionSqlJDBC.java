package com.tka.jdbc_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionSqlJDBC {

	private static String driverClass="com.mysql.cj.jdbc.Driver";
	private static String databaseUrl="jdbc:mySQL://localhost:3306/";
	private static String databaseName="class_1345";
	private static String databaseUsername="root";
	private static String databasePassoword="sa123";
	private static Connection connection=null;
	private static Statement statement=null;
	private static ResultSet resultSet=null;
	private static PreparedStatement preparedStatement=null;
	public ConnectionSqlJDBC() {
		
	}
	
	private void openConnection() {
		try {
			Class.forName(driverClass);
			connection=DriverManager.getConnection(databaseUrl+databaseName,databaseUsername,databasePassoword);
			
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	
	public void showStudentById(int studentId) {
		String query="select * from student where id=?";
		try {
			openConnection();
			preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, studentId);
			resultSet=preparedStatement.executeQuery();
			while(resultSet.next()) {
				IO.println("------");
				IO.println(resultSet.getInt(1));
				IO.println(resultSet.getString(2));
				IO.println(resultSet.getInt(3));
				IO.println(resultSet.getString(4));
				IO.println(resultSet.getString(5));
				IO.println(resultSet.getString(6));
			}
		}catch(SQLException e) {
			System.out.println(e);
		}finally {
			closeConnection();
		}
	}
	
	public void getAllStudentData() {
		String query="select * from student";
		
		try {
			openConnection();
			statement=connection.createStatement();
			resultSet=statement.executeQuery(query);
			while(resultSet.next()) {
				IO.println("------");
				IO.println(resultSet.getInt(1));
				IO.println(resultSet.getString(2));
				IO.println(resultSet.getInt(3));
				IO.println(resultSet.getString(4));
				IO.println(resultSet.getString(5));
				IO.println(resultSet.getString(6));
			}
		}catch(SQLException e) {
			System.out.println(e);
		}finally {
			closeConnection();
		}
	}
	
	private void closeConnection() {
		try {
			if(statement!=null)
				statement.close();
			if(connection!=null) {
			connection.close();
			}
			if(resultSet!=null)
				resultSet.close();
		}catch(SQLException e) {
			System.out.println(e);
		}catch(NullPointerException ex) {
			System.out.println(ex);
		}
	}
	void main() {
		
		ConnectionSqlJDBC connectionSqlJDBC=new ConnectionSqlJDBC();
//		connectionSqlJDBC.getAllStudentData();
		connectionSqlJDBC.showStudentById(1);
		
	}
}
