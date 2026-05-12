import java.util.Scanner;

public class Student {
    static void main(String[] args) {
        String name,school;
        int age,admission_no;
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter your name");
         name= scanner.next();

        System.out.println("enter your age");
        age= scanner.nextInt();

        System.out.println("enter your school");
        school= scanner.next();

        System.out.println("enter your admission number");
        admission_no =scanner.nextInt();

        System.out.println("************************");
        System.out.println("Name = "+name);
        System.out.println("Age = "+age);
        System.out.println("School = "+school);
        System.out.println("Admission Number = "+admission_no);
        System.out.println("************************");
    }
}
