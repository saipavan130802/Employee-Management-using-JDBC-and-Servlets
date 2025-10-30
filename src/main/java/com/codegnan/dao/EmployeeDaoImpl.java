package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.factories.ConnectionFactory;
import com.codegnan.model.Employee;

public class EmployeeDaoImpl implements EmployeeDao{

	@Override
	public String save(Employee employee) {
		String status="failure";
		String sql="insert into emp1 values(?,?,?,?)";
		try {
		if(findById(employee.getEno())==null) {
		try(Connection con=ConnectionFactory.getConnection();
			PreparedStatement ps=con.prepareStatement(sql)){
			ps.setInt(1, employee.getEno());
			ps.setString(2, employee.getEname());
			ps.setFloat(3, employee.getEsal());
			ps.setString(4,employee.getEaddr());
		if(ps.executeUpdate()==1) {
			status="success";
				}
			} 
		}else {				
			status="existed";
			}
		}catch(Exception e ) {
			e.printStackTrace();
		}
		return status;
	}

		@Override
		public Employee findById(int eno) {
			Employee employee=null;
			String sqlQuery="select * from emp1 where eno=?";
			try(Connection con=ConnectionFactory.getConnection();
					PreparedStatement ps=con.prepareStatement (sqlQuery)) {
						ps.setInt(1, eno);
						ResultSet rs=ps.executeQuery();
				if(rs.next()) {
						employee=new Employee();
						employee.setEno(rs.getInt("eno"));
					    employee.setEname(rs.getString("ename")); // CORRECTED: Get ename from DB
					    employee.setEsal(rs.getFloat("esal"));
					    employee.setEaddr(rs.getString("eaddr")); // CORRECTED: Get eaddr from DB
					}
			}catch(Exception e) {
					e.printStackTrace();
			}
			return employee;
		}

	// ... rest of the file remains the same
	@Override
	public List<Employee> findAll() {
		List<Employee> employees = new ArrayList<>();
		String sql = "select*from emp1";
		try (Connection con = ConnectionFactory.getConnection();
				PreparedStatement ps=con.prepareStatement (sql)){
			ResultSet rs = ps.executeQuery();
		while (rs.next()) {
				Employee emp = new Employee();
				emp.setEno(rs.getInt("eno"));
				emp.setEname(rs.getString("ename"));
				emp.setEsal(rs.getFloat("esal"));
				emp.setEaddr(rs.getString("eaddr"));
				employees.add(emp);
		}
		} catch (Exception e) {
		e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return employees;
	}

	@Override
	public String update (Employee employee) {
		String status = "failure";
		String updateQuery = "update emp1 set ename=?, esal=?, eaddr=? where eno=?";
		try (Connection con = ConnectionFactory.getConnection();
		     PreparedStatement ps = con.prepareStatement (updateQuery)) {
				ps.setString(1, employee.getEname());
				ps.setFloat(2, employee.getEsal());
				ps.setString(3, employee.getEaddr());
				ps.setInt(4, employee.getEno());
		if (ps.executeUpdate() == 1) {
				status = "success";
			}
		} catch (Exception e) {
				e.printStackTrace();
				}
				return status;
		}

	@Override
	public String deleteById(int eno) {
		String status = "failure";
		String sql = "delete from emp1 where eno=?";
		try (Connection con = ConnectionFactory.getConnection(); 
				PreparedStatement ps = con.prepareStatement (sql)) {
					ps.setInt(1, eno);
		if (ps.executeUpdate() == 1) {
					status = "success";
				}
		} catch (Exception e) {
				e.printStackTrace();
		}
				return status;
	}

}
