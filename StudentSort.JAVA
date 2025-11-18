import java.util.Scanner;
class Student {
 String name;
 String rollNumber;
 String address;
 double cgpa;
 public Student(String name, String rollNumber, String address, double cgpa) {
 this.name = name;
 this.rollNumber = rollNumber;
 this.address = address;
 this.cgpa = cgpa;
 }
}
class StudentSort {
 public static void selectionSort(Student[] students) {
 int n = students.length;
 for (int i = 0; i < n - 1; i++) {
 int minIndex = i;
 for (int j = i + 1; j < n; j++) {
 if (students[j].cgpa < students[minIndex].cgpa) {
 minIndex = j;
 }
 }
 Student temp = students[i];
 students[i] = students[minIndex];
 students[minIndex] = temp;
 }
 }
 public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
 System.out.print("Enter the number of students: ");
 int numStudents = scanner.nextInt();
 scanner.nextLine(); 
 Student[] students = new Student[numStudents];
 for (int i = 0; i < numStudents; i++) {
 System.out.println("Enter details for Student " + (i + 1) + ":");
 System.out.print("Name: ");
 String name = scanner.nextLine();
 System.out.print("Roll Number: ");
 String rollNumber = scanner.nextLine();
 System.out.print("Address: ");
 String address = scanner.nextLine();
 System.out.print("CGPA: ");
 double cgpa = scanner.nextDouble();
 scanner.nextLine();
 students[i] = new Student(name, rollNumber, address, cgpa);
 }
 selectionSort(students);
 System.out.println("\nStudents sorted by CGPA (non-decreasing order):");
 for (Student student : students) {
 System.out.println("Name: " + student.name);
 System.out.println("Roll Number: " + student.rollNumber);
 System.out.println("Address: " + student.address);
 System.out.println("CGPA: " + student.cgpa);
 System.out.println();
 }
 }
}

