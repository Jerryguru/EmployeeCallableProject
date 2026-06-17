package org.ar.main;

import org.ar.dao.EmployeeCallableDao;

public class UpdateEmployeeMain {
    public static void main(String[] args){
        EmployeeCallableDao dao = new EmployeeCallableDao();
        dao.updateEmployeeSalary(1,85000);
    }
}
