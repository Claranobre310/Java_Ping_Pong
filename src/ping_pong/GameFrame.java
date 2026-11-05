package ping_pong;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
				/* game frame */
public class GameFrame extends JFrame{
	
	GamePanel panel;

	GameFrame(){
		 panel = new GamePanel();
		 this.add(panel);
		 this.setTitle("Ping Pong");
		 this.setResizable(false);
		 this.setBackground(Color.pink);
		 this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		 this.pack();
		 this.setVisible(true);
		 this.setLocationRelativeTo(null);
		 
	}
}
