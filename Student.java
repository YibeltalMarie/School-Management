package university;
import java.util.ArrayList;
import java.io.*;
import java.sql.*;

public class Student{

    int id;
    String name;
    String department;
    String section ;
    int year;
    private static final String URL = "jdbc:mariadb://localhost:3306/university_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "mot94her";

    // ADD THIS STATIC BLOCK - Forces driver to load
    static {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
            System.out.println("✓ MariaDB Driver loaded successfully!");
        } catch (ClassNotFoundException e) {
            System.err.println("✗ MariaDB Driver not found!");
            e.printStackTrace();
        }
    }

    Student(int id, String name, String department, String section, int year){
        this.id = id;
        this.name = name;
        this.department = department;
        this.section = section;
        this.year = year;
    }
    
    public static void addStudent(ArrayList<Student> students){
        // try{
        // FileOutputStream fos = new FileOutputStream("student.ser");
        // ObjectOutputStream oos = new ObjectOutputStream(fos);
        // oos.writeObject(students);

        // fos.close();
        // oos.close();
        // }catch(Exception e){
        //     System.err.println("get"+ e.getMessage());
        // }
        
        try{

            Connection conn = DriverManager.getConnection(URL, DB_USER, DB_PASSWORD);
            String sql = "INSERT INTO students (id, name, department, section, year) VALUES (?, ?, ?, ?, ?);";
    
            PreparedStatement pstmt = conn.prepareStatement(sql);

            for(Student student : students){
                pstmt.setInt(1, student.id);
                pstmt.setString(2, student.name);
                pstmt.setString(3, student.department);
                pstmt.setString(4, student.section);
                pstmt.setInt(5, student.year);
                pstmt.addBatch();
            }

            int[] results = pstmt.executeBatch();
            pstmt.close();
            conn.close();

            System.out.println(results.length + "students added sucessfully!");
        }catch(Exception e){
            System.out.println("Error : " + e.getMessage());
        }

       
    }

    public static void showStudent(){
        // try{
        // FileInputStream fis = new FileInputStream("student.ser");
        // ObjectInputStream ois = new ObjectInputStream(fis);
        // ArrayList<Student> students = (ArrayList<Student>) ois.readObject();
        // System.out.println("###### List of All Students ##########");
        // System.out.println("id  "+" Name "+" Department "  + " Section "+ " year");
        // for(Student student : students){
        //     System.out.println(student.id +"  " + student.name + "  " + student.department + "  " + student.section + "  " + student.year);
        // }
        // }catch(Exception e){
        //     System.out.println("Get error " + e.getMessage());
        // }

        try{
            Connection conn = DriverManager.getConnection(URL, DB_USER, DB_PASSWORD);
    
            String sql = "SELECT * FROM students";
            Statement stmt = conn.createStatement();
    
            ResultSet rs = stmt.executeQuery(sql);
    
            System.out.println("##### List of Students #####");
            System.out.println(" Id  Name        Department   Section   Year");
            System.out.println("---------------------------------------------");
    
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String department = rs.getString("department");
                String section = rs.getString("section");
                int year = rs.getInt("year");
    
                System.out.println(id +"  "+ name +"     "+department+"  "+section+"  "+year);
            }
            rs.close();
            stmt.close();
            conn.close();
        }catch(Exception e){
            System.out.println("Error reading from database: "+ e.getMessage());
        }
        }

    public static void main(String[] args) {
        System.out.println("Student creating start");
        // Student s1 = new Student(1, "Yibeltal", "SWE", "D", 2026);
        // Student s2 = new Student(2, "Yitbarek", "SWE", "D", 2026);
        Student s3 = new Student(3, "Temesgen", "CS", "A", 2024);
        Student s4 = new Student(4, "Yerosen", "SWE", "D", 2025);
        Student s5 = new Student(5, "Yohanns", "ICT", "B", 2023);
        Student s6 = new Student(6, "Abaynew", "Socail", "F", 2022);

        System.err.println("Student create complete");
        ArrayList<Student> students = new ArrayList<>();
        // students.add(s1);
        // students.add(s2);
        // students.add(s3);
        // students.add(s4);
        // students.add(s5);
        // students.add(s6);
        
        // Student.addStudent(students);
        Student.showStudent();
    }
}
