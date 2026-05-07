package university;
import java.util.ArrayList;
import java.io.*;
import java.sql.*;

public class Teacher{

    int id;
    String name;
    String department;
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

    Teacher(int id, String name, String department){
        this.id = id;
        this.name = name;
        this.department = department;
    }


    public static void addTeacher(ArrayList<Teacher> teachers){

        // try{
        //     FileOutputStream fos = new FileOutputStream("teacher.ser");
        //     ObjectOutputStream oos = new ObjectOutputStream(fos);
        //     oos.writeObject(teachers);
    
        //     fos.close();
        //     fos.close();
        // }catch(Exception e){
        //     System.out.println("Get  Error Message: "+ e.getMessage());
        // }
        try{

            Connection conn = DriverManager.getConnection(URL, DB_USER, DB_PASSWORD);
            String sql = "INSERT INTO teacher (id, name, department) VALUES (?, ?, ?);";
    
            PreparedStatement pstmt = conn.prepareStatement(sql);

            for(Teacher teacher : teachers){
                pstmt.setInt(1, teacher.id);
                pstmt.setString(2, teacher.name);
                pstmt.setString(3, teacher.department);
                pstmt.addBatch();
            }

            int[] results = pstmt.executeBatch();
            pstmt.close();
            conn.close();

            System.out.println(results.length + "teachers added sucessfully!");
        }catch(Exception e){
            System.out.println("Error : " + e.getMessage());
        }
    }

    public static void showTeacher(){
        // try{
        //     FileInputStream fis = new FileInputStream("teacher.ser");
        //     ObjectInputStream ois = new ObjectInputStream(fis);
        //     ArrayList<Teacher> teachers = (ArrayList<Teacher>) ois.readObject();
        //     System.out.println("######### List of all Teachers ########");
        //     System.out.println("Id "+"  "+ "Name  "+ " Department");
        //     for(Teacher teacher : teachers){
        //         System.out.println(teacher.id + "  "+ teacher.name +"  "+ teacher.department);
        //     }

        // }catch(Exception e){
        //     System.out.println("Get error message: "+ e.getMessage());
        // }
        try{
            Connection conn = DriverManager.getConnection(URL, DB_USER, DB_PASSWORD);
    
            String sql = "SELECT * FROM teacher";
            Statement stmt = conn.createStatement();
    
            ResultSet rs = stmt.executeQuery(sql);
    
            System.out.println("##### List of Students #####");
            System.out.println(" Id  Name        Department ");
            System.out.println("----------------------------");
    
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String department = rs.getString("department");
    
                System.out.println(id +"  "+ name +"     "+department);
            }
            rs.close();
            stmt.close();
            conn.close();
        }catch(Exception e){
            System.out.println("Error reading from database: "+ e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Teacher t1 = new Teacher(1, "Getnet Assefa", "SWE");
        // Teacher t2 = new Teacher(2, "Chere ", "SWE");
        Teacher t3 = new Teacher(3, "Temesgen Marie", "CS");
        Teacher t4 = new Teacher(4, "Zewdie Tilahun", "Business");
        ArrayList<Teacher> teachers = new ArrayList<>();
        // teachers.add(t1);
        // teachers.add(t2);
        teachers.add(t3);
        teachers.add(t4);
        Teacher.addTeacher(teachers);
        Teacher.showTeacher();

    }
}

