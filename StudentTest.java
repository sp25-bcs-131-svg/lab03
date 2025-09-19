public class StudentTest{
    public static void main(String args[]){

        Student s1 = new Student();        
        Student s2 = new Student("Ali Khan", "Male", new Date(15, 3, 2002), "Lahore");
        Student s3 = new Student(s2);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println("Student 3 (Copy of Student 2)" + s3);

    }
}