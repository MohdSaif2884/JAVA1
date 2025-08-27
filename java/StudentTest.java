 class Student {
    String name;    
    int rollNo;    // Instance Variable
    String branch; // Instance Variable
    char section;  // Instance Variable
    static String collegeName = "KIET";  // Static Variable

    public Student(String name, int rollNo, String branch, char section) {
        this.name = name;
        this.rollNo = rollNo;
        this.branch = branch;
        this.section = section;
    }

    public void studying(int hours) {
        System.out.println("The student studies for " + hours + " hours");
    }

    public void playing(String sports) {
        System.out.println("The student plays " + sports);
    }

    public void display() {
        System.out.println("The name of the student is " + name);
    }
}

// 👇 अब public class का नाम StudentTest कर दिया
public class StudentTest {
    public static void main(String[] args) {
        Student student1 = new Student("Prakhar", 173, "CSE(AI)", 'C');
        Student student2 = new Student("PS", 1, "Medical", 'A'); // roll no 1

        student1.playing("Cricket");
        student1.studying(2);

        student1.display();
        student2.display();

        System.out.println(student1.collegeName);
        System.out.println(student2.collegeName);

        Student.collegeName = "Krishna Group of Institutions";

        System.out.println(student1.collegeName);
        System.out.println(student2.collegeName);
    }
}
