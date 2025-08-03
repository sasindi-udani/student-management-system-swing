import java.util.*;
import javax.swing.*;
import java.awt.*;
public class MarksSystem extends JFrame{
	public static Student[] studentArray = new Student[0];
	//public static Scanner input = new Scanner(System.in);
	
	public static void addNewStudent() {
		AddNewStudent student = new AddNewStudent();
		student.setSize(400,400);
		student.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		student.getContentPane().setBackground(new Color(54, 67, 105));
		student.setVisible(true);
		
		addstudent();

        //Scanner input = new Scanner(System.in);

        //System.out.print("Student has been added successfully. Do you want add new student?(y/n) ");
        /*char newStudent = input.next().charAt(0);
        if (newStudent == 'Y' || newStudent == 'y') {
            addNewStudent();
        } else if (newStudent == 'N' || newStudent == 'n') {
            Home home = new Home();
			home.setSize(400,400);
			home.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			home.getContentPane().setBackground(new Color(184, 191, 212));
			home.setVisible(true);
        } else {
            System.out.println("Incorrect Input!!!!!");
            Home home = new Home();
			home.setSize(400,400);
			home.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			home.getContentPane().setBackground(new Color(184, 191, 212));
			home.setVisible(true);
        }*/
		
	}
	public static void extendArray(){
		Student[] tempArray = new Student[studentArray.length+1];
		for(int i =0;i<studentArray.length;i++){
			tempArray[i]=studentArray[i];
		}
		studentArray=tempArray;
	}
	public static void addstudent() {
		extendArray();
        /*Scanner input = new Scanner(System.in);
		String id = "S00"+studentArray.length;        
        System.out.print("\nEnter Student Name : ");
        String name = input.nextLine();
        int prfMark=0;
        int dbmsMark=0;
        Student st1 = new Student(id,name,prfMark,dbmsMark);
        studentArray[studentArray.length-1]=st1;*/

    }
}
