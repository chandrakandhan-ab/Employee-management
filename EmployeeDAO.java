package in.kce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.util.DBUtil;

public class EmployeeDAO {
	//Store Employee
	public boolean saveEmployee(Employee employee) {

	    Connection connection = DBUtil.getConnection();

	    String query =
	    "insert into employee2(empId,empName,designation) values(?,?,?)";

	    try {

	        PreparedStatement preparedStatement =
	                connection.prepareStatement(query);

	        preparedStatement.setInt(1, employee.getEmpId());
	        preparedStatement.setString(2, employee.getEmpName());
	        preparedStatement.setString(3, employee.getDesignation());

	        int row = preparedStatement.executeUpdate();

	        if(row >= 1) {
	            return true;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	//update Employee
	boolean updateEmployee(Employee employee) {
		Connection connection=DBUtil.getConnection();
		String query="update employee2 set empName=?, designation=? where empId=?";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, employee.getEmpId());
			preparedStatement.setString(2, employee.getEmpName());
			preparedStatement.setString(3, employee.getDesignation());
			int row=preparedStatement.executeUpdate();
			if(row>=1) {
				return true;
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	//delete Employee
	boolean deleteEmployee(String empId) {
		Connection connection=DBUtil.getConnection();
		String query="delete from employee2 where empid=?";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1,empId);
			int row=preparedStatement.executeUpdate();
			if(row>=1) {
				return true;
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	//fetch one employee
	Employee getEmployee(String empId) {
		Connection connection=DBUtil.getConnection();
		String query="select * from employee2 where empid=?";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, empId);
			ResultSet rs= preparedStatement.executeQuery();
			Employee emp=new Employee();
			emp.setEmpId(rs.getInt(1));
			emp.setEmpName(rs.getString(2));
			emp.setDesignation(rs.getString(3));
			int row=preparedStatement.executeUpdate();
			if(row>=1) {
				return emp;
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
		
	}
	//fetch all employees
	ArrayList<Employee> getAllEmployees(){
		Connection connection=DBUtil.getConnection();
		String query="select * from employee2 ";
		ArrayList<Employee> al= new ArrayList<Employee>();
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			ResultSet rs= preparedStatement.executeQuery();
			while(rs.next()){
				Employee emp=new Employee();
				emp.setEmpId(rs.getInt(1));
				emp.setEmpName(rs.getString(2));
				emp.setDesignation(rs.getString(3));
				al.add(emp);
			}
			int row=preparedStatement.executeUpdate();
			if(row>=1) {
				return true;
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
}