import java.util.ArrayList;
import java.util.HashMap;

abstract class Person{
    String name;
    int id;

    public Person(String name,int id ){
        this.name=name;
        this.id=id;
    }
    public abstract void displayInfo();

}
class Student extends Person {
    ArrayList<String> enrolledCourses;
    public Student(String name, int id) {
        super(name, id);
        this.enrolledCourses= new ArrayList<>();
    }

    public void addCourse(String courseName){
        enrolledCourses.add(courseName);
    }

    @Override
    public void displayInfo() {
        System.out.println("სტუდენტი: " + name + "\nID: " + id );
        System.out.println("კურსები: " + enrolledCourses );
    }
}

class Lecturer extends Person{
    ArrayList<String> teachingCourses;
    public Lecturer(String name, int id){
    super(name,id);
    this.teachingCourses=new ArrayList<>();
    }

    public void addTeachingCourses(String courseName){
        teachingCourses.add(courseName);
    }

    @Override
    public void displayInfo() {
        System.out.println("ლექტორი " + name + "\nID: " + id );
        System.out.println("მისი კურსები: " + teachingCourses );
    }
}

class Course{
    String courseName;
    Lecturer lecturer;
    ArrayList<Student> students;

    public Course(String courseName, Lecturer lecturer){
        this.courseName=courseName;
        this.lecturer=lecturer;
        this.students=new ArrayList<>();
        lecturer.addTeachingCourses(courseName);

    }
    public void addStudents(Student student){
        students.add(student);
        student.addCourse(this.courseName);
    }

    public void displayCourseInfo(){
        System.out.println("კურსი:" + courseName);
        System.out.println("ლექტორი:" + lecturer.name);
        System.out.println("სტუდენტები:");
        for(Student s: students){
            System.out.print(s.name + " ");
        }
         System.out.println();
    }
    public void removeStudent(Student student){
        students.remove(student);
        student.enrolledCourses.remove(this.courseName);

    }
}

public class Main{
    public static void main(String[] args){
        HashMap<Integer, Student>studentsMap = new HashMap<>();
        HashMap<String, Course>coursesMap=new HashMap<>();

        Student s1= new Student("ქეთი", 1);
        Student s2= new Student("ქეთო", 2);
        Student s3= new Student("მაყვალა", 3);
        Lecturer l1= new Lecturer("ანასტასია", 100);

        studentsMap.put(s1.id,s1);
        studentsMap.put(s2.id,s2);
        studentsMap.put(s3.id,s3);

        Course mathCourse = new Course("Mathematics", l1);
        coursesMap.put(mathCourse.courseName, mathCourse);
        mathCourse.addStudents(s1);
        mathCourse.addStudents(s2);
        mathCourse.addStudents(s3);
        coursesMap.put(mathCourse.courseName,mathCourse);

        mathCourse.displayCourseInfo();
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
        l1.displayInfo();

        System.out.println("\n სტუდენტი:" +s3.name + "\nკურსების რაოდენობა:" + s3.enrolledCourses.size());

        int searchId=3;
        //int searchId=6; ეს მეორე ვარიანტისთვის ამას რომ გავუშვებთ ამოაგდებს ვერ მოიძებნაო.
        if(studentsMap.containsKey(searchId)){
            System.out.println("სტუდენტი ნაპოვნია.");
            studentsMap.get(searchId).displayInfo();
        }else {
            System.out.println("სტუდენტი ვერ მოიძებნა.");
        }

        System.out.println("\n მაყვალას ამოშლა და ახალი სია.");
        mathCourse.removeStudent(s3);

        mathCourse.displayCourseInfo();
    }
}


