package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private String departmentId;
    @Setter private String departmentName;

    public static int nextId = 1;

    public Department(String departmentName) {
        this.departmentId = null;
        this.departmentName = null;
    }

    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == char) {
            return true;
        } else {
            false;
        }
    }
}
