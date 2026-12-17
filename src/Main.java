public class Main{
    public static void main(String[] args) {
        Student student1 = new Student("Ali", 101, 75);
        Student student2 = new Student("Sara", 102, 45);

        System.out.println("Student 1:");
        student1.displayInfo();
        System.out.println();

        System.out.println("Student 2:");
        student2.displayInfo();
        System.out.println();

        System.out.println("After updating Sara's grade:");
        student2.updateGrade(65);
        System.out.println("Grade: 65");
        System.out.println();

        if (student1.isPassed()) {
            System.out.println("Ali: Passed");
        } else {
            System.out.println("Ali: Failed");
        }

        if (student2.isPassed()) {
            System.out.println("Sara: Passed");
        } else {
            System.out.println("Sara: Failed");
        }
    }
}