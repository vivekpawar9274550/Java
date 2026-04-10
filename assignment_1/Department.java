package assignment_1;

public class Department {
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println(s1);
        // s1.calculateAverage();
        // s1.calculatePercentage();

        Student s2 = new Student("ABC",new int[]{30,40,50});
        System.out.println(s2);
        // s2.calculateAverage();
        // s2.calculatePercentage();

        Student.displayStudentCount();
        
        Student [] students = new Student[2];
        students[0] = s1;
        students[1] = s2;
        
        for(int i= 0 ; i<students.length;i++){
            System.out.println("Student Average and percentage : ");
            students[i].calculateAverage();
            students[i].calculatePercentage();
        }
    }
}