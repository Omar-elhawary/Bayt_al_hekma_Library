public class Student extends Member {
    private int grade;

    public Student(int id, String name, int grade) {
        super(id, name, "Student", 3);
        this.grade = grade;
    }
    @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }
}
