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
	}
}
