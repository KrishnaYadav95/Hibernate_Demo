package org.example;

import jakarta.persistence.*;

@Entity// this annotation this class is allowing to send data to database
@Table(name="Student_table")
public class student {
    @Id // this makes the private int id primary key
    private int id;
    @Column(name="First_name")
    private String name;
    @Column(name="studentClass")
    private String studentClass;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "engMarks", column = @Column(name = "engMarks")),
            @AttributeOverride(name = "mathMarks", column = @Column(name = "mathMarks")),
            @AttributeOverride(name = "compMarks", column = @Column(name = "compMarks"))
    })
    private marks student_marks;
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }

    @Override
    public String toString() {
        return "student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", studentClass='" + studentClass + '\'' +
                '}';
    }

    public marks getStudent_marks() {
        return student_marks;
    }

    public void setStudent_marks(marks student_marks) {
        this.student_marks = student_marks;
    }
}
