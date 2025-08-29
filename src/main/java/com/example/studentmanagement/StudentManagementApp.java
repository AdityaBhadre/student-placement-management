package com.example.studentmanagement;
import java.util.Scanner;

public class StudentManagementApp {
    public static void main(String args[]){
        StudentService service = new StudentService();
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Find Student By Id");
            System.out.println("4. Delete Student Record");
            System.out.println("5. Exit");
            System.out.print("Choose an Option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    Student student = new Student(id,name,course);
                    service.addStudent(student);
                    break;

                case 2:
                    for(Student s : service.getAllStudents()){
                        System.out.println(s);
                    }
                    break;

                case 3:
                    System.out.print("Enter Student Id: ");
                    id = sc.nextInt();
                    System.out.print(service.findStudentById(id));
                    break;

                case 4:
                    System.out.print("Enter Student Id: ");
                    id = sc.nextInt();
                    if(service.removeStudent(id)){
                        System.out.print("Student record is deleted");
                    }else{
                        System.out.print("Record not found");
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try Again.");
            }

        }
    }
}
