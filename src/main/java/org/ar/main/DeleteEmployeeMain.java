package org.ar.main;

import org.ar.dao.EmployeeCallableDao;

public class DeleteEmployeeMain {
    public static void main(String[] args) {

        EmployeeCallableDao dao =
                new EmployeeCallableDao();

        dao.deleteEmployee(2);
    }
}
