import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Home extends JFrame implements ActionListener{
	JLabel title;
	JButton addNewStudent;
	JButton addNewStudentWithMarks;
	JButton addMarks;
	JButton updateStudentDetails;
	JButton updateMarks ;
	JButton deleteStudent;
	JButton printStudentDetails;
	JButton printStudentRanks;
	JButton bestInPRF;
	JButton bestInDBMS;
	JButton exit;
	MarksSystem system;
	
	Home(MarksSystem system){
		this.system=system;
		title = new JLabel();
		title.setText("STUDENT MARKS MANAGEMENT SYSTEM");
		title.setForeground(Color.BLACK);
		this.setLayout(new FlowLayout());
		
		addNewStudent = new JButton("[1]Add New Student");
		addNewStudentWithMarks = new JButton("[2]Add New Student With marks");
		addMarks = new JButton("[3]Add Marks");
		updateStudentDetails = new JButton("[4]Update Student Details");
		updateMarks  = new JButton("[5]Update Marks");
		deleteStudent = new JButton("[6]Delete Student");
		printStudentDetails = new JButton("[7]PrintStudent Details");
		printStudentRanks = new JButton("[8]Print Student Ranks");
		bestInPRF = new JButton("[9]Best in Programming Fundamentals");
		bestInDBMS = new JButton("[10]Best in Database Management System");
		exit = new JButton("[11]Exit");
		
		this.add(title);
		
		addNewStudent.addActionListener(this);
		this.add(addNewStudent);
		this.add(addNewStudentWithMarks);
		this.add(addMarks);
		this.add(updateStudentDetails);
		this.add(updateMarks);
		this.add(deleteStudent);
		this.add(printStudentDetails);
		this.add(printStudentRanks);
		this.add(bestInPRF);
		this.add(bestInDBMS);
		this.add(exit);
	}
	public void actionPerformed(ActionEvent e) { 
		if(e.getSource()==addNewStudent){
			system.addNewStudent();
		}
	}
}
