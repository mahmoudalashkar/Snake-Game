package Snakee;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import java.util.ArrayList;

public class SnakeGame extends JPanel implements ActionListener, KeyListener{
	private class Tile{
		int x;
		int y;
		Tile(int x, int y){
			this.x = x;
			this.y = y;
		}
	}
int boardWidth;
int boardHeight;
int tilesize = 35;
Image backgroundimg;
Image foodimg;
Tile snakeHead;
Tile food;
Random random;

ArrayList<Tile> snakebody;
//game logic
Timer gameLoop;
int velocityX;
int velocityY;
boolean gameover = false;
public SnakeGame(int boardWidth, int boardHeight){
	 this.boardWidth = boardWidth;
	 this.boardHeight = boardHeight;
	 setPreferredSize(new Dimension(boardWidth, boardHeight));
	
	// backgroundimg = new ImageIcon(getClass().getResource("/snakeimages/ggg.png")).getImage();
	// foodimg = new ImageIcon(getClass().getResource("/snakeimages/ap.png")).getImage();
	 
	addKeyListener(this);
	setFocusable(true);
	
	 snakeHead = new Tile(5,5);
	 snakebody = new ArrayList<Tile>();
	 food = new Tile(30,30);
	 random = new Random();
	 placeFood();
	 velocityX =0;
	 velocityY=0;
	 gameLoop = new Timer(120, this);
	 gameLoop.start();
}

	 public void paintComponent(Graphics g) {
		 super.paintComponent(g);
		 draw(g);
	 
}

public void draw( Graphics g) {
	g.setColor(new Color(30,30,30));
	g.fillRect(0, 0, boardWidth, boardHeight);

	g.setColor(Color.red);
	
	g.fillRoundRect(food.x*tilesize, food.y*tilesize, tilesize, tilesize, 20,20);
	g.setColor(new Color(0, 150,0 ));
	g.fillRoundRect(snakeHead.x *tilesize,snakeHead.y *tilesize, tilesize, tilesize, 10,10);
	
	for(int i=0 ; i< snakebody.size();i++) {
		Tile snakepart = snakebody.get(i);
		g.setColor(new Color(0,200,0));
	g.fillRoundRect(snakepart.x *tilesize, snakepart.y*tilesize, tilesize, tilesize, 10, 10 );
	}
	g.setColor(Color.white);
	g.setFont(new Font("Arial", Font.PLAIN, 32));
	if(gameover) {
		g.drawString("Game Over: " + String.valueOf(snakebody.size()), tilesize -16, tilesize);}
}
public void placeFood() {
	food.x = random.nextInt(boardWidth/tilesize);
	food.y = random.nextInt(boardHeight/tilesize);
}

public boolean collision(Tile t1, Tile t2) {
	return t1.x == t2.x && t1.y == t2.y;
}
public void move() {
	if(collision(snakeHead,food)) {
		snakebody.add(new Tile(food.x,food.y));
		placeFood();
	}
	for(int i = snakebody.size() -1; i>=0;i--) {
		Tile snakepart = snakebody.get(i);
		if(i==0) {
			snakepart.x = snakeHead.x;
			snakepart.y = snakeHead.y;
		}
		else {
			Tile prevsnakepart = snakebody.get(i-1);
			snakepart.x = prevsnakepart.x;
			snakepart.y = prevsnakepart.y;
		}
	}
	snakeHead.x += velocityX;
	snakeHead.y += velocityY;
	
	//gameover conditions
	for(int i=0; i<snakebody.size(); i++) {
		Tile snakepart = snakebody.get(i);
		if(collision(snakeHead, snakepart)) {
			gameover = true;
		}
		
	}
	if(snakeHead.x*tilesize < 0  || snakeHead.y*tilesize < 0 || 
			snakeHead.x*tilesize > boardWidth - 15|| snakeHead.y*tilesize >= boardHeight - 15) {
		gameover = true;
	}
	
	
}



@Override
public void keyPressed(KeyEvent e) {
	
	if ( e.getKeyCode() == KeyEvent.VK_UP && velocityY != 1) {
		velocityX =0;
		velocityY = -1;
	}
	else if(e.getKeyCode() == KeyEvent.VK_DOWN && velocityY != -1) {
		velocityX=0;
		velocityY=1;
	}
	else if(e.getKeyCode() == KeyEvent.VK_RIGHT && velocityX != -1) {
		velocityX=1;
		velocityY=0;
	}else if(e.getKeyCode() == KeyEvent.VK_LEFT && velocityX != 1) {
		velocityX=-1;
		velocityY=0;
	}
}



@Override
public void actionPerformed(ActionEvent e) {
	move();
	repaint();
	if(gameover) {
		gameLoop.stop();
	}
	
}

@Override
public void keyTyped(KeyEvent e) {
	// TODO Auto-generated method stub
	
}


@Override
public void keyReleased(KeyEvent e) {
	// TODO Auto-generated method stub
	
}

}
