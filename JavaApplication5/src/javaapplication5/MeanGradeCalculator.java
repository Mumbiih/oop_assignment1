package javaapplication5;

public class MeanGradeCalculator {
    public static double meanGrade(double[] grades) {
        if (grades.length != 10) {
            throw new IllegalArgumentException("Array must contain exactly 10 grades.");
        }
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / 10;
    }

    public static double meanGrade(double[] grades, int numGrades) {
        if (grades.length != 3 || numGrades != 3) {
            throw new IllegalArgumentException("Array must contain exactly 3 grades.");
        }
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / 3;
    }
}