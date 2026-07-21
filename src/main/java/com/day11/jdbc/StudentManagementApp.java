package com.day11.jdbc;

import java.util.Scanner;

public class StudentManagementApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
        StudentDAO studentDAO = new StudentDAO();

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    scanner.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();

                    scanner.nextLine();

                    System.out.print("Enter Course: ");
                    String course = scanner.nextLine();

                    Student student = new Student(name, age, course);

                    studentDAO.addStudent(student);

                    break;

                case 2:

                    studentDAO.viewStudents();

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    int updateId = scanner.nextInt();

                    scanner.nextLine();

                    System.out.print("Enter New Name: ");
                    String updateName = scanner.nextLine();

                    System.out.print("Enter New Age: ");
                    int updateAge = scanner.nextInt();

                    scanner.nextLine();

                    System.out.print("Enter New Course: ");
                    String updateCourse = scanner.nextLine();

                    Student updateStudent = new Student(updateId, updateName, updateAge, updateCourse);

                    studentDAO.updateStudent(updateStudent);

                    break;

                case 4:

                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId = scanner.nextInt();

                    studentDAO.deleteStudent(deleteId);

                    break;

                case 5:

                    System.out.println("Thank You!");

                    scanner.close();

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");

            }

        }


	}

}
