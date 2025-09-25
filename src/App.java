import javax.swing.JFrame;

import Snakee.SnakeGame;

public class App {

	public static void main(String[] args) {
		int boardwidth = 640;
		int boardheight = boardwidth;
		JFrame frame = new JFrame("Snake");
		frame.setVisible(true);
		frame.setSize(boardwidth,boardheight);
		frame.setLocationRelativeTo(null);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		SnakeGame snakegame = new SnakeGame(boardwidth, boardheight);
		frame.add(snakegame);
		frame.pack();
		snakegame.requestFocus();
	}

}

