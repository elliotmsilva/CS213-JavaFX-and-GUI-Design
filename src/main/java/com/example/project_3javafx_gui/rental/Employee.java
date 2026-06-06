package com.example.project_3javafx_gui.rental;

/**
 * An enumerator containing employee names and the department they are in.
 * @author Elliot Silva and Sebastian Clarke
 */
public enum Employee {
    CERAVOLO (Department.BAIT),
    HARPER (Department.EE),
    KAUR (Department.ITI),
    LIM (Department.EE),
    PATEL (Department.CS),
    RAMESH (Department.MATH),
    TAYLOR (Department.MATH),
    ZIMNES (Department.CS);

    private final Department dept;

    /**
     * Assigns each employee a department.
     * @param department the department of the employee
     */
    Employee(Department department){
        this.dept = department;
    }

    /**
     * Retrieves the department an employee is in.
     * @return the department
     */
    public Department getDept() {
        return dept;
    }
}
