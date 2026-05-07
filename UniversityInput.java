package university;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.ArrayList;

public class UniversityInput extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("University System");
        
        // Create tabs
        TabPane tabPane = new TabPane();
        
        // Student Tab
        Tab studentTab = new Tab("Add Student");
        VBox studentBox = new VBox(10);
        studentBox.setPadding(new Insets(20));
        
        TextField studentId = new TextField();
        studentId.setPromptText("ID");
        
        TextField studentName = new TextField();
        studentName.setPromptText("Name");
        
        TextField studentDept = new TextField();
        studentDept.setPromptText("Department");
        
        TextField studentSection = new TextField();
        studentSection.setPromptText("Section");
        
        TextField studentYear = new TextField();
        studentYear.setPromptText("Year");
        
        Button studentBtn = new Button("Add Student");
        Label studentStatus = new Label();
        
        studentBtn.setOnAction(e -> {
            try {
                int id = Integer.parseInt(studentId.getText());
                String name = studentName.getText();
                String dept = studentDept.getText();
                String section = studentSection.getText();
                int year = Integer.parseInt(studentYear.getText());
                
                Student s = new Student(id, name, dept, section, year);
                ArrayList<Student> list = new ArrayList<>();
                list.add(s);
                Student.addStudent(list);
                
                studentStatus.setText("✓ Student added!");
                studentId.clear(); studentName.clear(); 
                studentDept.clear(); studentSection.clear(); studentYear.clear();
            } catch(Exception ex) {
                studentStatus.setText("Error: " + ex.getMessage());
            }
        });
        
        studentBox.getChildren().addAll(
            new Label("ID:"), studentId,
            new Label("Name:"), studentName,
            new Label("Department:"), studentDept,
            new Label("Section:"), studentSection,
            new Label("Year:"), studentYear,
            studentBtn, studentStatus
        );
        studentTab.setContent(studentBox);
        
        // Teacher Tab
        Tab teacherTab = new Tab("Add Teacher");
        VBox teacherBox = new VBox(10);
        teacherBox.setPadding(new Insets(20));
        
        TextField teacherId = new TextField();
        teacherId.setPromptText("ID");
        
        TextField teacherName = new TextField();
        teacherName.setPromptText("Name");
        
        TextField teacherDept = new TextField();
        teacherDept.setPromptText("Department");
        
        Button teacherBtn = new Button("Add Teacher");
        Label teacherStatus = new Label();
        
        teacherBtn.setOnAction(e -> {
            try {
                int id = Integer.parseInt(teacherId.getText());
                String name = teacherName.getText();
                String dept = teacherDept.getText();
                
                Teacher t = new Teacher(id, name, dept);
                ArrayList<Teacher> list = new ArrayList<>();
                list.add(t);
                Teacher.addTeacher(list);
                
                teacherStatus.setText("✓ Teacher added!");
                teacherId.clear(); teacherName.clear(); teacherDept.clear();
            } catch(Exception ex) {
                teacherStatus.setText("Error: " + ex.getMessage());
            }
        });
        
        teacherBox.getChildren().addAll(
            new Label("ID:"), teacherId,
            new Label("Name:"), teacherName,
            new Label("Department:"), teacherDept,
            teacherBtn, teacherStatus
        );
        teacherTab.setContent(teacherBox);
        
        tabPane.getTabs().addAll(studentTab, teacherTab);
        
        Scene scene = new Scene(tabPane, 400, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}