package ping_pong;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
	

public class Paddle extends Rectangle{ //Paddle - Subclasse da super classe Rectangle.
	int id;
	int speed = 12;
	int yVelocity;
	Paddle(int x, int y, int PADDLE_WIDTH, int PADDLE_HEIGHT, int id){
		super(x,y,PADDLE_WIDTH,PADDLE_HEIGHT);
		this.id=id;
		
	}
	public void keyPressed(KeyEvent e) {
		switch (id) /* vai avaliar os conteudos da variavel id*/ {
		case 1:
			if (e.getKeyCode()==KeyEvent.VK_W) { /* SE A PESSOA DIGITAR W*/
				setYDirection(-speed);
				move();
			}
			if (e.getKeyCode()==KeyEvent.VK_S) { /* BAIXO*/
				setYDirection(speed);
				move();
				}
			break;
		case 2:
			if (e.getKeyCode()==KeyEvent.VK_UP) { /* teclas da direita do pc*/
				setYDirection(-speed);
				move();
			}
			if (e.getKeyCode()==KeyEvent.VK_DOWN) { /* BAIXO*/
				setYDirection(speed);
				move();
				
				}
		break;
		}
	}
	public void keyReleased(KeyEvent e) {
		switch (id) {
		case 1:
			if (e.getKeyCode()==KeyEvent.VK_W) { /* SE A PESSOA DIGITAR W*/
				setYDirection(0);
				move();
			}
			if (e.getKeyCode()==KeyEvent.VK_S) { /* BAIXO*/
				setYDirection(0);
				move();
				}
			break;
		case 2:
			if (e.getKeyCode()==KeyEvent.VK_UP) { /* teclas da direita do pc*/
				setYDirection(0);
				move();
			}
			if (e.getKeyCode()==KeyEvent.VK_DOWN) { /* BAIXO*/
				setYDirection(0);
				move();
				
				}
		break;
		
		}
	}
	public void setYDirection(int yDirection) {
		 yVelocity = yDirection; 
	}
	public void move() {	
		y = (y + yVelocity);
	}
	public void draw(Graphics g) {	
		if( id == 1) {
			g.setColor(Color.magenta);
			g.fillRect(x, y, width, height);
		}
		else{
			g.setColor(Color.cyan);
			g.fillRect(x, y, width, height);
			}
	}
}