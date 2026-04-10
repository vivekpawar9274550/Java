package assignment_1;
import java.util.Arrays;
public class Student {
    private static int studentCount = 0;
    private String name;
    private int roll_no;
    private int [] marks = new int[3];

    public Student() {
        // studentCount++;
        // name = "DS";
        // roll_no = 1;
        // marks[0] = 90;
        // marks[1] = 80;
        // marks[2] = 70;
        // // marks = new int[] {90,80,70};

        this("DS", new int[] {90,80,70});
    }
   
    public Student(String name, int[] marks) {
        studentCount++;
        this.name = name;
        this.roll_no = studentCount;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int[] getMarks() {
        return marks;
    }

    public void setmarks(int[] marks) {
        this.marks = marks;
    }

    public static void displayStudentCount(){
        System.out.println("Total number of students : " + studentCount);
    }

    public float total_sum = 0;
    public void calculateAverage(){
        total_sum = 0;
        for(int mark : marks){ //for(int i = 0; i< marks.length;i++)
            total_sum += mark;
        }
        System.out.println("Average of marks = " + total_sum/marks.length);
    }
    public void calculatePercentage(){
        float percentage = (total_sum/300) * 100;
        System.out.println("Percentage = " + percentage);
    }
    
    public String toString() {
        return "Student [name=" + name + ", roll_no=" + roll_no + ", marks=" + Arrays.toString(marks) + "]";
    }

    // public static void main(String[] args) {
    //     Student s1 = new Student();
    //     System.out.println(s1);
    //     Student s2 = new Student("ABC",new int[]{30,40,50});
    //     System.out.println(s2);
    //     Student.displyStudentCount();
    // }
}