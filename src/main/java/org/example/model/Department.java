package org.example.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;
import org.example.util.Util;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Department {
    private String departmentId;
    private String departmentName;
    public static int nextId = 1;

    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null) return false;
        return departmentName.matches("^[a-zA-Z\\s]+$");
    }

    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId++);
            this.departmentName = Util.toTitleCase(departmentName);
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}