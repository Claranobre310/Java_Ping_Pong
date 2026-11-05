package ping_pong;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class GamePanel extends JPanel implements Runnable{
	 
	static final int GAME_WIDTH = 1000;	/* O final ta sendo usado pra impedir q a gnt acidentalmente modifique + tarde. Usar a keyword final tbm ajuda o programa a ser executado mais rápido */
	static final int GAME_HEIGHT = (int)(GAME_WIDTH * (0.5555)); /* tam tradicional de uma mesa de ping-pong*/
	static final Dimension SCREEN_SIZE = new Dimension (GAME_WIDTH,GAME_HEIGHT);
	static final int BALL_DIAMETER = 30;
	static final int PADDLE_WIDTH = 40;
	static final int PADDLE_HEIGHT = 100;
	Thread gameThread;
	Image image;
	Graphics graphics;
	Random random;
	Paddle paddle1;
	Paddle paddle2;
	Bola bola;
	Score score;
	
	GamePanel(){
		newPaddles();
		newBola();
		score = new Score(GAME_WIDTH,GAME_HEIGHT);
		this.setFocusable(true);
		this.addKeyListener(new AL());
		this.setPreferredSize(SCREEN_SIZE);
		
		gameThread = new Thread(this);
		gameThread.start();
	}
	private void newPaddles() {		// se der erro é essa parte aqui do programa (muito provavel.) se mesmo tirando e fazendo de novo der td errado fazer a classe ( de nvo)
		// TODO Auto-generated method stub
		
	}
	public void newBola() {
		
	} /* sempre que chamar ele dá outra bola, p qdo a bola n pegar na bordinha por ex. */
	public void newBorda() {
		
	}
	/*mesma coisa pra borda*/
	public void paint(Graphics g) {
		image = createImage(getWidth(),getHeight()); //metodos
		graphics = image.getGraphics();
		draw(graphics);
		g.drawImage(image,0,0,this);	//coordenadas
		}
	public void draw(Graphics g) {}
	public void move() {
		
	}
	public void checaColisao() {
		
	}
	public void run() {
		//loop do jogo 
		long lastTime =  System.nanoTime();
		double qtClicks  = 60.0;
		double ns = 1000000000 / qtClicks; //nanossegundos
		double delta = 0;
		while (true) {
			long now = System.nanoTime();
			delta += (now - lastTime)/ns;
			lastTime = now;
			if (delta >= 1) {
				move();
				checaColisao();
				repaint();
				delta--;
				System.out.println("teste!");
			}
		}
	}
	public class AL extends KeyAdapter{							/* ACTION LISTENER */
		public void keyPressed(KeyEvent e) {
			
		}
		public void keyReleased(KeyEvent e) {
			
		}
	}
	
	
}
