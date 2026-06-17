package org.ar.main;

import org.ar.dao.EmployeeCallableDao;
import org.ar.entity.Employee;

public class EmployeeMain {
    public  static  void main(String[] args){
        Employee employee  = new Employee(0,"Paramesh",89564,"Developer");
        Employee emp1  = new Employee(0,"GuruParamesh",88564,"JavaDeveloper");
        Employee emp3  = new Employee(0,"JerryParamesh",96564,"BACKENDDeveloper");
        Employee emp4  = new Employee(0,"Param",88564,"FULLSTACKDeveloper");
        Employee emp5  = new Employee(0,"Jerry",86543,"TESTER");

        EmployeeCallableDao dao = new EmployeeCallableDao();
        int id = dao.addEmployee(employee);
        System.out.println("Employee Added: "+id);
        System.out.println("Employee Added: " + dao.addEmployee(employee));
        System.out.println("Employee Added: " + dao.addEmployee(emp1));
        System.out.println("Employee Added: " + dao.addEmployee(emp3));
        System.out.println("Employee Added: " + dao.addEmployee(emp4));
        System.out.println("Employee Added: " + dao.addEmployee(emp5));
    }
}

















/*
* 1. Create Database
        ↓
2. Create Table
        ↓
3. Create Procedure
        ↓
4. Create Maven Project
        ↓
5. Add Dependency
        ↓
6. Entity Class
        ↓
7. DB Connection Class
        ↓
8. DAO Class
        ↓
9. Main Class
        ↓
10. Run
* */