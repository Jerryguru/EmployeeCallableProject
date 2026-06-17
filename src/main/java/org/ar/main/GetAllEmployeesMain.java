package org.ar.main;

import org.ar.dao.EmployeeCallableDao;
import org.ar.entity.Employee;

import java.util.List;

public class GetAllEmployeesMain {
    public static void main(String[] args) {

        EmployeeCallableDao dao = new EmployeeCallableDao();

        List<Employee> employees = dao.getAllEmployees();

        for(Employee emp : employees){

            System.out.println(emp.getId() + " " + emp.getName() + " " + emp.getSalary() + " " + emp.getDepartment());
        }
}}
