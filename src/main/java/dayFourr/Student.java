package dayFourr;

public class Student {
    private String name;
    private int grade;


    public Student(String name, int grade) {
        this.name = name;
        setGrade(grade);
    }


    public String getName() {
        return name;
    }

    public void setGrade(int grade) {
        if (grade >= 0 && grade <= 100) {
            this.grade = grade;
        } else {
            System.out.println(" grade allows values between 0–100");
        }
    }


    public int getGrade() {
        return grade;
    }
}

