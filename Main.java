public class Main{
    public static void main(String[] args){

        Student student1 = new Student();
        student1.name = "Snehal";
        student1.rollNumber = 45;
        student1.marks = 60;

        Student student2 = new Student();
        student2.name = "Riya";
        student2.rollNumber = 55;
        student2.marks = 56;

        student1.displayDetails();
        student2.displayDetails();

    }
}
