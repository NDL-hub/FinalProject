package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private String departmentId;
    private String departmentName;

    private static int nextId = 1;

    public Department(String departmentName) {

        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = "D" + String.format("%02d", nextId);
            this.departmentName = departmentName;
            nextId++;
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {

            char ch = departmentName.charAt(i);

            if (!Character.isLetter(ch) && ch != ' ') {
                return false;
            }
        }

        return true;
    }

    public void setDepartmentName(String departmentName) {

        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = departmentName;
        }
    }
}
