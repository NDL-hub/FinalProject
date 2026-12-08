package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@EqualsAndHashCode
@Getter
@Setter
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    public static int nextId = 1;

    public Student(Address address, Department department, Gender gender, String studentName) {
        this.address = address;
        this.department = department;
        this.gender = gender;
        this.registeredCourses = registeredCourses;
        this.studentId = String.format("%06d", nextId);
        this.studentName = studentName;
    }
}
