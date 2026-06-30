import java.util.*;

// ========================
// Interface (Realization)
// ========================

// =======================================================
// SOLID Principles:
// ISP (Interface Segregation Principle)
// - Payment contains only one responsibility: making payments.
// - Classes implementing this interface are not forced to
//   implement unnecessary methods.
//
// OCP (Open/Closed Principle)
// - New payment methods (CashPayment, CardPayment, UpiPayment)
//   can be added without modifying existing code.
//
// DIP (Dependency Inversion Principle)
// - High-level classes depend on this abstraction rather than
//   a concrete payment implementation.

interface Payment {
    void makePayment(double amount);
}

// Realization of the Payment interface.
// New payment implementations can be created without
// modifying the Student class (OCP).
// Implementation
class OnlinePayment implements Payment {
    public void makePayment(double amount) {
        System.out.println("Payment Done: " + amount + " (Online)");
    }
}

// ========================
// Base Class
// ========================

// =======================================================
// Base class for all people.
//
// LSP (Liskov Substitution Principle)
// Student and Teacher inherit from Person and can be used
// wherever a Person object is expected.
// =======================================================
class Person {
    protected int id;
    protected String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void displayBasicInfo() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}

// ========================
// Course
// ========================
// SRP (Single Responsibility Principle)
// Handles only course-related information.
class Course {
    private String courseName;

    public Course(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseName() {
        return courseName;
    }
}

// ========================
// Fee (Composition)
// ========================
// SRP (Single Responsibility Principle)
// Responsible only for fee management.
class Fee {
    private double amount;
    private String status = "Pending";

    public void payFee(double amount) {
        this.amount = amount;
        this.status = "Paid";
    }

    public String getStatus() {
        return status;
    }
}

// ========================
// Attendance (Composition)
// ========================
// SRP (Single Responsibility Principle)
// Responsible only for attendance calculation.
class Attendance {
    private int total;
    private int attended;

    public void setAttendance(int total, int attended) {
        this.total = total;
        this.attended = attended;
    }

    public double calculate() {
        return (total == 0) ? 0 : (attended * 100.0) / total;
    }
}

// ========================
// Exam + Result
// ========================
// SRP (Single Responsibility Principle)
// Responsible only for examination marks and result.
class Exam {
    private int marks;

    public Exam(int marks) {
        this.marks = marks;
    }

    public String getResult() {
        return (marks >= 40) ? "Pass" : "Fail";
    }

    public int getMarks() {
        return marks;
    }
}

// ========================
// Account (Composition)
// ========================
// SRP (Single Responsibility Principle)
// Responsible only for maintaining account balance.
class Account {
    private double balance;

    public void deposit(double amount) {
        balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}

// ========================
// Hostel
// ========================
// SRP (Single Responsibility Principle)
// Responsible only for hostel information.
class Hostel {
    private String hostelName;

    public Hostel(String name) {
        this.hostelName = name;
    }

    public void display() {
        System.out.println("Hostel: " + hostelName);
    }
}

// ========================
// Student (Main Interaction Class)
// ========================

// =======================================================
// Student class
//
// Demonstrates:
// - Inheritance (extends Person)
// - Composition (Fee, Attendance, Account, Exam)
// - Association (Course, Hostel)
// - DIP: Depends on Payment interface instead of a
//   concrete payment class.
// =======================================================
class Student extends Person {

    private int rollNo;
    private Course course;
    private Fee fee = new Fee();
    private Attendance attendance = new Attendance();
    private Account account = new Account();
    private Exam exam;
    private Hostel hostel;

    public Student(int id, String name, int rollNo, Course course) {
        super(id, name);
        this.rollNo = rollNo;
        this.course = course;
    }

    // =======================================================
// Dependency Inversion Principle (DIP)
//
// Student depends on the Payment interface rather than
// OnlinePayment directly.
//
// Different payment methods can be passed:
// new OnlinePayment()
// new CashPayment()
// new CardPayment()
//
// This also supports Open/Closed Principle because new
// payment implementations can be added without modifying
// this method.
// =======================================================
    // Payment interaction (SOLID: Dependency Inversion)
    public void payFee(double amount, Payment payment) {
        payment.makePayment(amount);
        fee.payFee(amount);
        account.deposit(amount);
    }

    public void markAttendance(int total, int attended) {
        attendance.setAttendance(total, attended);
    }

    public void takeExam(int marks) {
        exam = new Exam(marks);
    }

    public void assignHostel(Hostel h) {
        this.hostel = h;
    }

    public void display() {
        displayBasicInfo();
        System.out.println("Roll No: " + rollNo);
        System.out.println("Course: " + course.getCourseName());
        System.out.println("Fee Status: " + fee.getStatus());
        System.out.println("Attendance: " + attendance.calculate() + "%");

        if (exam != null) {
            System.out.println("Marks: " + exam.getMarks());
            System.out.println("Result: " + exam.getResult());
        }

        if (hostel != null) {
            hostel.display();
        }

        System.out.println("Account Balance: " + account.getBalance());
    }
}

// ========================
// Teacher
// ========================
// Demonstrates inheritance.
// LSP: Teacher can be treated as a Person.
class Teacher extends Person {
    private String subject;

    public Teacher(int id, String name, String subject) {
        super(id, name);
        this.subject = subject;
    }

    public void display() {
        displayBasicInfo();
        System.out.println("Subject: " + subject);
    }
}

// ========================
// Library (Aggregation)
// ========================
// Aggregation
// Library exists independently of students.
//
// SRP:
// Responsible only for book management.
class Library {
    private List<String> books = new ArrayList<>();

    public void addBook(String book) {
        books.add(book);
    }

    public void displayBooks() {
        System.out.println("\nLibrary Books:");
        for (String b : books) {
            System.out.println("- " + b);
        }
    }
}

// ========================
// Department (Aggregation)
// ========================
// Aggregation
// Department manages collections of students and teachers.
//
// SRP:
// Responsible only for department management.
class Department {
    private List<Student> students = new ArrayList<>();
    private List<Teacher> teachers = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public void addTeacher(Teacher t) {
        teachers.add(t);
    }

    public void display() {
        System.out.println("\n--- Students ---");
        for (Student s : students) {
            s.display();
            System.out.println();
        }

        System.out.println("\n--- Teachers ---");
        for (Teacher t : teachers) {
            t.display();
            System.out.println();
        }
    }
}

// ========================
// MAIN CLASS
// ========================
// =======================================================
// Main Application
//
// Responsibilities:
// - Provides menu-driven interface.
// - Creates objects.
// - Demonstrates OOP concepts.
// - Demonstrates UML relationships.
// - Demonstrates SOLID principles.
// =======================================================
public class CollegeManagementApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Department dept = new Department();
        Library lib = new Library();

        int choice;

        do {
            System.out.println("\n===== College Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Teacher");
            System.out.println("3. Add Book");
            System.out.println("4. Display All");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Roll No: ");
                    int roll = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course: ");
                    String cname = sc.nextLine();

                    Student s = new Student(id, name, roll, new Course(cname));

                    // Inputs
                    System.out.print("Enter Fee: ");
                    double fee = sc.nextDouble();
                    s.payFee(fee, new OnlinePayment());

                    System.out.print("Total Classes: ");
                    int total = sc.nextInt();

                    System.out.print("Attended Classes: ");
                    int attended = sc.nextInt();
                    s.markAttendance(total, attended);

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();
                    s.takeExam(marks);

                    sc.nextLine();
                    System.out.print("Enter Hostel Name: ");
                    String hostel = sc.nextLine();
                    s.assignHostel(new Hostel(hostel));

                    dept.addStudent(s);
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int tid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String tname = sc.nextLine();

                    System.out.print("Enter Subject: ");
                    String subject = sc.nextLine();

                    dept.addTeacher(new Teacher(tid, tname, subject));
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Enter Book Name: ");
                    String book = sc.nextLine();
                    lib.addBook(book);
                    break;

                case 4:
                    dept.display();
                    lib.displayBooks();
                    break;

                case 5:
                    System.out.println("Exit Done");
                    break;
            }

        } while (choice != 5);

        sc.close();
    }
}
