import javax.swing.*;
import java.awt.*;
class Main{
	public static void main(String args[]){
		MarksSystem system = new MarksSystem();
		
		Home home = new Home(system);
		home.setSize(400,400);
		home.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		home.getContentPane().setBackground(new Color(184, 191, 212));
		home.setVisible(true);
		
	}
}
