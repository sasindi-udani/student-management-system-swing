import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddNewStudent extends JFrame{
	JLabel title;
	MarksSystem system;
	
	
	AddNewStudent(MarksSystem system){
		this.system=system;
		title = new JLabel();
		title.setText("ADD NEW STUDENT");
		title.setForeground(Color.WHITE);
		this.setLayout(new FlowLayout());
		this.add(title);
	}
}

