package org.project.reportcard.model;

public enum Grade {
    A_PLUS("A+", 90),
    A("A", 80),
    B("B", 70),
    C("C", 60),
    D("D", 50),
    F("F", 0);

    private final String label;
    private final double minPercent;
    Grade(String label, double minPercent){
        this.label = label;
        this.minPercent = minPercent;
    }

    public static Grade from(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Percentage must be 0-100: " + percentage);
        }
        if(percentage >= 90){
            return Grade.A_PLUS;
        }
        for (Grade grade : values()) {
            if (percentage > grade.minPercent) {
                return grade;
            }
        }
        return F;   // never reached, since F starts at 0
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
