public class Student {
    private String name;
    private  int studentId;
    private double grade;

    public Student(String name, int studentId, double grade) {
        this.name = name;
        this.studentId = studentId;
        this.grade = grade;
    }
    public void displayInfo (){
        System.out.println("Name: " + this.name);
        System.out.println("Student ID: " + this.studentId);
        System.out.println("Grade: " + this.grade);
    }
    public void updateGrade(double newGrade) {
        this.grade = newGrade;
    }
    public boolean isPassed (){
        return (this.grade>=50);
    }
public String getGradeLetter(){
        if (grade>90){
            return "A";
        }else if (grade>80){
            return "B";
        }else if (grade>70){
            return "C";
        } else if (grade>60){
            return "D";
        } else  {
            return "F";
        }
}


}
