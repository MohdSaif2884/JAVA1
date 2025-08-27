  package Exam;

class Pen {
    String color;
    String type;

    public void writen() {
        System.out.println("Write something");
    } 

    public void printcolor() {  // method name lowercase
        System.out.println(this.color);
    }
}

public class Oops {
    public static void main(String[] arg) {
        Pen p = new Pen();
        p.color = "Blue";
        p.type = "Gel";
22bh
        p.writen();
        p.printcolor();  // match method name exactly
    }
}
