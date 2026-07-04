package org.example;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class marks {
    @Column(name="engMarks")
private double engMarks;
    @Column(name="mathMarks")
private double mathMarks;
    @Column(name="compMarks")
private double compMarks;

    public double getEngMarks() {
        return engMarks;
    }

    public void setEngMarks(double engMarks) {
        this.engMarks = engMarks;
    }

    public double getMathMarks() {
        return mathMarks;
    }

    public void setMathMarks(double mathMarks) {
        this.mathMarks = mathMarks;
    }

    public double getCompMarks() {
        return compMarks;
    }

    public void setCompMarks(double compMarks) {
        this.compMarks = compMarks;
    }

}
