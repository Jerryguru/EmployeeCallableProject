package org.ar.dao;

import org.ar.entity.Employee;
import org.ar.util.DBConnection;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class EmployeeCallableDao {
    public int addEmployee(Employee employee) {
        String sql = "{call AddEmployee(?,?,?,?)}";
        try (Connection con = DBConnection.getConnection()) {
            CallableStatement cstmt = con.prepareCall(sql);
            cstmt.setString(1, employee.getName());
            cstmt.setDouble(2, employee.getSalary());
            cstmt.setString(3, employee.getDepartment());
            cstmt.registerOutParameter(4, Types.INTEGER);
            cstmt.execute();
            int id = cstmt.getInt(4);
            return id;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        //UPDATE EMPLOYEE SALARY ----------
    }

    public void updateEmployeeSalary(int id, double salary) {

        String sql = "{call UpdateEmployeeSalary(?,?)}";
        try (Connection con = DBConnection.getConnection()) {
            CallableStatement cstmt = con.prepareCall(sql);
            cstmt.setInt(1, id);
            cstmt.setDouble(2, salary);
            cstmt.execute();
            System.out.println("Salary Updated Successfully");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //Delete Employee
    public void deleteEmployee(int id) {

        String sql = "{call DeleteEmployee(?)}";

        try (Connection con = DBConnection.getConnection()) {

            CallableStatement cstmt = con.prepareCall(sql);

            cstmt.setInt(1, id);

            cstmt.execute();

            System.out.println("Employee Deleted Successfully");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    // Get All Employee Details
    public List<Employee> getAllEmployees() {

        String sql =
                "{call GetAllEmployees()}";

        List<Employee> employees = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            CallableStatement cstmt = con.prepareCall(sql);

            ResultSet rs = cstmt.executeQuery();

            while (rs.next()) {

                Employee employee = new Employee();

                employee.setId(rs.getInt("emp_id"));

                employee.setName(rs.getString("emp_name"));

                employee.setSalary(rs.getDouble("salary"));

                employee.setDepartment(rs.getString("department"));

                employees.add(employee);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return employees;
    }
}
