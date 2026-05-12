
import java.util.ArrayList;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author Kiet
 */
public class Main {

    public static void main(String[] args) {
        // tạo vài Student (giả sử class Student đã có)
        Student studentOne = new Student("S001", "Alice", 3.5);
        Student studentTwo = new Student("S002", "Bob", 3.7);
        Student studentThree = new Student("S003", "Charlie", 3.9);
        Student studentFour = new Student("S004", "David", 3.6);
        Student studentFive = new Student("S005", "Eve", 3.8);

        // dùng MyArrayList (lớp bạn đã tạo)
        MyArrayList myStudentList = new MyArrayList();
        myStudentList.addStudent(studentOne);
        myStudentList.addStudent(studentTwo);
        myStudentList.addStudent(studentThree);
        myStudentList.addStudent(studentFour);
        myStudentList.addStudent(studentFive);

        // Gọi đúng tên phương thức: printStudents()
        System.out.println("List of Students:");
        myStudentList.printStudents();

        // tìm theo id
        String searchId = "S006";
        Student foundStudent = myStudentList.findStudentById(searchId);
        System.out.println("Result:");
        if (foundStudent != null) {
            System.out.println(foundStudent.toString());
        } else {
            System.out.println("Not found");
        }
        Student maxStudent = myStudentList.getStudentWithMaxGpa();
        System.out.println("\nStudent with highest GPA:");
        System.out.println(maxStudent);

        Student minStudent = myStudentList.getStudentWithMinGpa();
        System.out.println("\nStudent with lowest GPA:");
        System.out.println(minStudent);

        // Cập nhật GPA cho sinh viên theo ID
        String updateId = "S002";
        double newGpa = 3.95;

        boolean isUpdated = myStudentList.updateGpaById(updateId, newGpa);
        System.out.println("Update GPA Result:");

        if (isUpdated) {
            System.out.println("Update successful.");
            myStudentList.printStudents(); // in danh sách sau khi cập nhật
        } else {
            System.out.println("Update failed. Student not found.");
        }
        // Xóa sinh viên theo ID
        String removeId = "S003";
        boolean isRemoved = myStudentList.removeStudentById(removeId);

        System.out.println("Remove Student Result:");
        if (isRemoved) {
            System.out.println("Remove successful.");
            myStudentList.printStudents(); // in danh sách sau khi xóa
        } else {
            System.out.println("Remove failed. Student not found.");
        }

        System.out.println("---------- End ----------");
    }
}
