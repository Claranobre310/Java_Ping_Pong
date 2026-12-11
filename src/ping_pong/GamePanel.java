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
		paddle1 = new Paddle(0, (GAME_HEIGHT / 2)-(PADDLE_HEIGHT/2), PADDLE_WIDTH, PADDLE_HEIGHT,1); //Esse 1 meio que fica como o 'id' do paddle 1
		paddle2 = new Paddle((GAME_WIDTH - PADDLE_WIDTH), ((GAME_HEIGHT / 2)-(PADDLE_HEIGHT/2)) , PADDLE_WIDTH, PADDLE_HEIGHT,2);
		
	}
	public void newBola() {
		random = new Random();
		bola = new Bola((GAME_WIDTH/2)-(BALL_DIAMETER/2), (GAME_HEIGHT/2)-(BALL_DIAMETER/2), BALL_DIAMETER, BALL_DIAMETER); /* (x, y) */
		
		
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
	
	public void draw(Graphics g) {
		paddle1.draw(g);
		paddle2.draw(g);
		bola.draw(g);
		score.draw(g);
	}
	
	public void move() {
		paddle1.move();
		paddle2.move();
		bola.move();
	}
	
	public void checaColisao() {
		if (bola.y <= 0) {
			bola.setYDirection(-bola.yVelocity);
			
		}
		if (bola.y >= GAME_HEIGHT-BALL_DIAMETER) {
			bola.setYDirection(-bola.yVelocity);
			
		}
		//colide bolas c os paineizinhos do lado
		if (bola.intersects(paddle1)) {
		    bola.xVelocity = Math.abs(bola.xVelocity) + 1;
		    if (bola.yVelocity > 0) bola.yVelocity++;
		    else bola.yVelocity--;
		    bola.setXDirection(bola.xVelocity);
		    bola.setYDirection(bola.yVelocity);
		}
		if (bola.intersects(paddle2)) {
		    bola.xVelocity = -(Math.abs(bola.xVelocity) + 1);
		    if (bola.yVelocity > 0) bola.yVelocity++;
		    else bola.yVelocity--;
		    bola.setXDirection(bola.xVelocity);
		    bola.setYDirection(bola.yVelocity);
		}
		
		if (paddle1.y<=0) {
			paddle1.y=0;}
		if (paddle1.y >= (GAME_HEIGHT-PADDLE_HEIGHT)) {
				paddle1.y = (GAME_HEIGHT-PADDLE_HEIGHT);}
		if (paddle2.y<=0) {
			paddle2.y=0;}
		if (paddle2.y >= (GAME_HEIGHT-PADDLE_HEIGHT)) {
				paddle2.y = (GAME_HEIGHT-PADDLE_HEIGHT);}
		
		//da pra algum jogador ponto e cria novo painel e bola
		
		if (bola.x <= 0) {
			score.player2++;
			newPaddles();
			newBola();
			System.out.println("Player 2:" + score.player2);
		}
		if (bola.x >= GAME_WIDTH - BALL_DIAMETER) {
			score.player1++;
			newPaddles();
			newBola();
			System.out.println("Player 1:" + score.player1);
		}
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
			}
		}
	}
	public class AL extends KeyAdapter{							/* ACTION LISTENER */
		public void keyPressed(KeyEvent e) {
			paddle1.keyPressed(e);
			paddle2.keyPressed(e);
			
		}
		public void keyReleased(KeyEvent e) {
			paddle1.keyReleased(e);
			paddle2.keyReleased(e);
		}
	}
	
	
}
