import java.util.*;

public class StudentManagementSystem {
    private static final ArrayList<Student> students = new ArrayList<Student>();
    private static  final Set<Student> courseEnrollment = new HashSet<>();
    private static final Map<Integer, Student> studentMap = new HashMap<>();
    public static void main(String[] args) {

        StudentManagementSystem sms = new StudentManagementSystem();
        sms.initializeStudents();
        sms.printAllStudents();
        sms.demonstrateAddRemove();
        sms.manageCourseEnrollment();
        sms.mapStudent();
        sms.retrieveStudentById(2);
    }

    private void initializeStudents(){
        Student s1 = new Student(1,"Shohidur Rahman","Software Engineering");
        Student s2 = new Student(2,"Tawrat Rahman","Software Engineering");
        Student s3 = new Student(4,"Sinha Rahman","Software Engineering");
        Student s4 = new Student(1,"Soumik Deb","Computer Science and Engineering");
        Student s5 = new Student(3,"Rakib","Genetic Engineering");
        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);
        students.add(s5);
    }

    private void printAllStudents(){
        System.out.println("All Students ");
        for(Student s: students){
            System.out.println(s);
        }
    }

    private void demonstrateAddRemove(){
        System.out.println("===ArrayList Operations===");
        Student newStudent = new Student(12,"Bob","Data Science");
        students.add(2,newStudent);
        System.out.println("After adding new student: ");
        printAllStudents();
        students.remove(3);
        System.out.println("After removing 3rd index object: ");
        printAllStudents();
    }

    private void manageCourseEnrollment(){
        System.out.println("===Course Enrollment Operations===");
        courseEnrollment.add(students.get(0));
        courseEnrollment.add(students.get(1));
        courseEnrollment.add(students.get(2));

        boolean added = courseEnrollment.add(new Student(1,"Tarek Rahman","Political Science"));
        if(!added){
            System.out.println("Not added because of same Id");
        }
        boolean isEnrolled = courseEnrollment.contains(students.get(0));
        if(isEnrolled) System.out.println("Student is already enrolled");
        else System.out.println("Student is not enrolled");

        System.out.println("Enrolled Students: ");
        for (Student s: courseEnrollment){
            System.out.println(s);
        }
    }

    private void mapStudent(){
        for(Student s: students){
            studentMap.put(s.getStudentId(),s);
        }
    }

    private void retrieveStudentById(int id){
        System.out.println("===Retrieving Student by their Id: ");
        Student found = studentMap.get(id);

        if(found!=null){
            System.out.println("Retrieved Student :"+ found);
        }
        else System.out.println("Id: "+ id + " not found ");

    }
}
